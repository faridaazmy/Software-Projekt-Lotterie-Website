package kickstart.user.service;

import kickstart.user.data.BettingGroup;
import kickstart.user.data.Customer;
import kickstart.user.data.CustomerToBettingGroup;
import kickstart.user.repository.BettingGroupRepository;
import kickstart.user.repository.CustomerRepository;
import kickstart.user.repository.CustomerToBettingGroupRepository;
import lombok.AllArgsConstructor;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor

/**
 * für die Verwaltung von Customern und deren Beziehung zu BetiingGroups.

 */
public class CustomerService {
	private final CustomerRepository customerRepository;
	private final BettingGroupRepository bettingGroupRepository;
	private final UserAccountManagement userAccountManagement;
	private final CustomerToBettingGroupRepository cbgRepository;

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
}
