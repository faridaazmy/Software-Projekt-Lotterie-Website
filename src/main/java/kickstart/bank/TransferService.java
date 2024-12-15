package kickstart.bank;

import jakarta.transaction.Transactional;
import kickstart.user.data.Consumer;
import kickstart.user.data.Customer;
//import kickstart.user.repository.CustomerRepository;
import kickstart.user.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@RequiredArgsConstructor
@Service
public class TransferService {
	private final CompanyAccountService companyAccountService;
	private final ConsumerService consumerService;
	//private Consumer sender;
	//private Customer customer;


	// a. Validation: check if required amount is greater than consumer balance (return error)
	@Transactional
	public String processWithdrawal(double amount, String consumerUsername, Model model) {

		Consumer sender = consumerService.getConsumer(consumerUsername);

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





	public void TransferPage(Customer sender, Model model) {
		// Format the balance and add to model
		NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.GERMANY);
		String formattedBalance = currencyFormatter.format(companyAccountService.balanceOfSender(sender));
		model.addAttribute("balance", formattedBalance);
	}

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
}
