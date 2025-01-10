package kickstart.bank;

import jakarta.transaction.Transactional;
import kickstart.bet.TimeManager;
import kickstart.bet.UBet;
import kickstart.bet.repository.ULottoRepo;
import kickstart.user.data.*;
//import kickstart.user.repository.CustomerRepository;
import kickstart.user.repository.CBGToBetRepository;
import kickstart.user.service.BettingGroupService;
import kickstart.user.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Dienst zur Abwicklung von Überweisungen wie Abhebungen, Einzahlungen und Überweisungshistorie
 */
@RequiredArgsConstructor
@Service
public class TransferService {
	private final CompanyAccountService companyAccountService;
	private final ConsumerService consumerService;
	private final CBGToBetRepository cBGToBetRepository;
	private final CompanyAccountRepository companyAccountRepository;
	private final ULottoRepo uLottoRepo;
	private final BettingGroupService bettingGroupService;

	//private Consumer sender;
	//private Customer customer;

	/**
	 * Verarbeitet eine Abhebung für den Consumer.
	 *
	 * @param amount           der abzuhebende Betrag
	 * @param consumerUsername der Benutzername des Consumer, der die Abhebung vornimmt
	 * @param model            das Modell zur Übergabe von Attributen an die Ansicht
	 * @return eine String, der das Ergebnis der Operation angibt („error“ oder „success“)
	 */
	@Transactional
	public String processWithdrawal(double amount, String consumerUsername, Model model) {

		Consumer sender = consumerService.getConsumer(consumerUsername);

		// a. Validation: check if required amount is greater than consumer balance (return error)
		if (amount <= 0) {
			model.addAttribute("error", "Amount can't be negative");
			return "error";
		}
		if (amount > companyAccountService.balanceOfSender(sender)) {
			model.addAttribute("error", "Amount can't be greater than balance");
			return "error";
		}

		// b. Call consumer.withdraw(amount): i. Reduce consumer balance

		// ii. Add in accountancy transaction with amount
		Transfer withdrawal = new Transfer(sender, Type.WITHDRAWAL, LocalDateTime.now(), -amount);

		// c. Call companyAccount.save(Transfer): Pass transfer class with amount, current date and details
		companyAccountService.save(withdrawal);
		return "success";
	}


	/**
	 * Processes a deposit for a consumer.
	 *
	 * @param amount           der einzuzahlende Betrag
	 * @param model            das Modell zur Übergabe von Attributen an die Ansicht
	 * @param consumerUsername der Benutzername des Kunden, der die Einzahlung vornimmt
	 * @return  ein String, der das Ergebnis der Operation angibt („redirect:/customerTransfer“ oder „customerTransfer“)
	 */
	@Transactional
	public String processDeposit(double amount, Model model, String consumerUsername) {
		if (amount <= 0) {
			model.addAttribute("error", "Amount can't be negative");
			return "error";
		}

		Consumer sender = consumerService.getConsumer(consumerUsername);
		// ii.	Add in accountancy transaction with amount
		Transfer deposit = new Transfer(sender, Type.DEPOSIT, LocalDateTime.now(), amount);
		//c. Call companyAccount.save(Transfer):
		//i. Pass transfer class with amount, current date and details
		sender.getTransfers().add(deposit);


		companyAccountService.save(deposit);
		consumerService.saveConsumer(sender);

		return "redirect:/customerTransfer";
	}

	/**
	 * Bereitet die Überweisungsseite mit dem Saldo des Kunden vor.
	 *
	 * @param sender der Verbraucher, der die Überweisung tätigt
	 * @param model  das Modell zur Übergabe von Attributen an die Ansicht
	 */
	public void TransferPage(Consumer sender, Model model) {
		// Format the balance and add to model
		NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.GERMANY);
		String formattedBalance = currencyFormatter.format(companyAccountService.balanceOfSender(sender));
		model.addAttribute("balance", formattedBalance);
	}

	/**
	 * Ruft die Transaktionen für einen Verbraucher ab und fügt sie dem Modell hinzu.
	 *
	 * @param model            das Modell zur Übergabe von Attributen an die Ansicht
	 * @param consumerUsername den Benutzernamen des Verbrauchers, dessen Transaktionen abgerufen werden sollen
	 */
	public void transferHistoryTable(Model model, String consumerUsername) {
		// c. Transfer Table Display:
		// i. Get List of Transfer from CompanyAccount.GetTransferHistoryByConsumer() which returns a Transfer[] Array
		Consumer sender = consumerService.getConsumer(consumerUsername);
		List<Transfer> transfers = companyAccountService.findBySender(sender);

		if (transfers == null) {
			transfers = new ArrayList<>();
		}
		// ii. Sort Transfer[] Date Desc
		transfers.sort((t1, t2) -> t2.getDate().compareTo(t1.getDate()));

		// iii. Iterate on the Transfer[] and use it to build the table (HTML implementation)
		model.addAttribute("transferArray", transfers);
	}

	public void payOutBettingGroups() {
		List<CBGToBet> cbgToBets = cBGToBetRepository.findAll();

		cbgToBets.forEach(cbg -> {
			System.out.println(cbg.getCustomerToBettingGroup().getCustomer());
			System.out.println(cbg.getLeverage());
			System.out.println(cbg.getUBet().getWin());
			System.out.println(cbg.getUBet().getOriginal().getPrice());

			if(cbg.getUBet().getWin() != 0){
				double amount = Math.floor(cbg.getUBet().getWin() * 100 * cbg.getLeverage()) / 100.0;
				companyAccountRepository.save(new Transfer(cbg.getCustomerToBettingGroup().getCustomer(), Type.BETTING_GROUP, LocalDateTime.now(), amount));
			}
		});
	}

	public void payOutLottoGroup() {
		uLottoRepo.findAll().stream().filter(l -> l.getConsumer() instanceof BettingGroup && l.getOriginal().isActive()).forEach(l -> {
				AtomicInteger amount = new AtomicInteger(((BettingGroup) l.getConsumer()).getMembers().size());
				((BettingGroup) l.getConsumer()).getMembers().forEach(m -> {
					if (companyAccountService.balanceOfSender(m.getCustomer()) < l.getOriginal().getPrice().getNumber().doubleValue()) {
						bettingGroupService.warnMember(m.getBettingGroup().getUserAccount().getUsername(), m.getCustomer().getID());
						amount.decrementAndGet();
						return;
					}
				});
				((BettingGroup) l.getConsumer()).getMembers().forEach(m -> {
					if (companyAccountService.balanceOfSender(m.getCustomer()) >= l.getOriginal().getPrice().getNumber().doubleValue()) {
						companyAccountRepository.save(new Transfer(m.getCustomer(), Type.LOTTO_FOR_BETTING_GROUP, TimeManager.getInstance().getCurrentTime(), -l.getOriginal().getPrice().getNumber().doubleValue() / amount.get()));
						companyAccountRepository.save(new Transfer(m.getCustomer(), Type.LOTTO_WIN_FROM_BETTING_GROUP, TimeManager.getInstance().getCurrentTime(), l.getWin() / (double) amount.get()));
					}
				});
			});
	}
}