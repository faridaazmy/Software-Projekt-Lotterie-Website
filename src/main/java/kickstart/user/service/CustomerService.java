package kickstart.user.service;

import kickstart.bank.CompanyAccountRepository;
import kickstart.bank.CompanyAccountService;
import kickstart.bank.Transfer;
import kickstart.bank.TransferService;
import kickstart.bet.Bet;
import kickstart.bet.UBet;
import kickstart.bet.UBetService;
import kickstart.bet.USoccerBet;
import kickstart.user.data.BettingGroup;
import kickstart.user.data.CBGToBet;
import kickstart.user.data.Customer;
import kickstart.user.data.CustomerToBettingGroup;
import kickstart.user.repository.BettingGroupRepository;
import kickstart.user.repository.CBGToBetRepository;
import kickstart.user.repository.CustomerRepository;
import kickstart.user.repository.CustomerToBettingGroupRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

import org.salespointframework.catalog.Product.ProductIdentifier;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;

import static kickstart.bank.Type.BET_FOR_BETTING_GROUP;


@Service
@RequiredArgsConstructor

/**
 * für die Verwaltung von Customern und deren Beziehung zu BetiingGroups.

 */
public class CustomerService {
	private final CustomerRepository customerRepository;
	private final BettingGroupRepository bettingGroupRepository;
	private final UserAccountManagement userAccountManagement;
	private final CustomerToBettingGroupRepository cbgRepository;
	private final CBGToBetRepository cbgToBetRepository;
	private final UBetService ubetService;
	private final CompanyAccountService companyAccountService;
	private final BettingGroupService bettingGroupService;
	private final CompanyAccountRepository companyAccountRepository;
	/**
	 * Fügt eine BettinGroup zu einem Customer hinzu.
	 *
	 * @param userAccount UserAccounts des Customers.
	 * @param bettingGroupId die ID der BettingGroup, die hinzugefügt werden soll..
	 */

	public void addBettingGroup(UserAccount userAccount, Long bettingGroupId) {
		Customer customer = customerRepository.findByUserAccount(userAccount);
		BettingGroup bettingGroup= bettingGroupRepository.findById(bettingGroupId).get();

		CustomerToBettingGroup cbg = cbgRepository.save(new CustomerToBettingGroup(customer, bettingGroup));


			customer.addBettingGroup(cbg); //TODO Falls der Customer schonmal gekickt wurde, kann er nicht nochmal hinzugefügt werden
			bettingGroup.addMember(cbg);

			customerRepository.save(customer);
			bettingGroupRepository.save(bettingGroup);

	}

	/**
	 * Entfernt Customer aus einer BettinGroup (zB wenn er 10 Warnungen erhalten hat)
	 * @param userAccount UserAccount des Customers um diesen genau zu identifizieren
	 * @param bettingGroupId ID der Betting Group um diese genau zu identifizieren
	 */
	public void removeBettingGroup(UserAccount userAccount, Long bettingGroupId) {
		Customer customer = customerRepository.findByUserAccount(userAccount);
		BettingGroup bettingGroup= bettingGroupRepository.findById(bettingGroupId).get();

		customer.removeBettingGroup(cbgRepository.save(new CustomerToBettingGroup(customer, bettingGroup)));

		customerRepository.save(customer);
	}

	/**
	 * Erstellt einen neuen Customer
	 * @param userAccount mit dem ein Customer erstellt werden soll
	 * @return der erstellte Customer wird zurückgegeben 
	 */
	public Customer createCustomer(UserAccount userAccount) {
		Customer customer = new Customer(userAccount);
		return customerRepository.save(customer);

	}

	 //TODO need to wait for the implementation of the Bet class connected with Consumer.class
	 public void leverageGroupBet(String customer_username, long groupId, Long bet_id, String memberPassword, int leverage) {
	 	Customer customer = customerRepository.findByUserAccount(userAccountManagement.findByUsername(customer_username).get());
	 	BettingGroup bettingGroup = bettingGroupRepository.findById(groupId).get();
	 	//UBet bet = ubetService.getUBetsbyConsumer(bettingGroup).stream().filter(b -> b.getID().equals(bet_id)).findFirst().get();
		 UBet bet = ubetService.getUBetById(bet_id);
	 	CustomerToBettingGroup cbg = customer.getGroups().stream().filter(c -> c.getBettingGroup().getID() == groupId).findFirst().get();
		System.out.println(leverage);
		System.out.println(bet.getOriginal().getPrice().getNumber().doubleValue());
		 ((USoccerBet) bet).getMoneyBet();


	 	CBGToBet cbgToBet = new CBGToBet(cbg, bet, 1);
		 if(cbg.getMemberPassword()!=null){
			if (cbg.getMemberPassword().equals(memberPassword)) {
				if ((leverage * ((USoccerBet) bet).getMoneyBet()) > companyAccountService.balanceOfSender(customer)) {
				bettingGroupService.warnMember(bettingGroup.getUserAccount().getUsername(), customer.getID());
				return;
			}
				Transfer transfer = new Transfer(customer, BET_FOR_BETTING_GROUP, LocalDateTime.now(), (-1)*leverage*((USoccerBet) bet).getMoneyBet());
				companyAccountRepository.save(transfer);
				cbgToBet.setLeverage(leverage);
				System.out.println("SET LEVERAGE TO " + leverage);
			}
			else{
				Transfer transfer = new Transfer(customer, BET_FOR_BETTING_GROUP, LocalDateTime.now(), (-1)*((USoccerBet) bet).getMoneyBet());
				companyAccountRepository.save(transfer);
			}
	 	}
		 else  {
			if (( ((USoccerBet) bet).getMoneyBet())  > companyAccountService.balanceOfSender(customer)) {
				bettingGroupService.warnMember(bettingGroup.getUserAccount().getUsername(), customer.getID());
				return;
			}
			Transfer transfer = new Transfer(customer, BET_FOR_BETTING_GROUP, LocalDateTime.now(), (-1)*((USoccerBet) bet).getMoneyBet());
			companyAccountRepository.save(transfer);
			}
		cbgToBetRepository.save(cbgToBet);
     }

	 public Customer findByUsername(String customer_username) {
		return customerRepository.findByUserAccount(userAccountManagement.findByUsername(customer_username).get());
	}
}
