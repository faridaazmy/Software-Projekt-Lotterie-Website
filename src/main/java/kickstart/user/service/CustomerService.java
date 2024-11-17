package kickstart.user.service;

import kickstart.user.data.BettingGroup;
import kickstart.user.data.Customer;
import kickstart.user.repository.BettingGroupRepository;
import kickstart.user.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor

public class CustomerService {

	private final CustomerRepository customerRepository;
	private final BettingGroupRepository bettingGroupRepository;
	private final UserAccountManagement userAccountManagement;

	public void addBettingGroup(UserAccount userAccount, String bettingGroupEmail) {
		Customer customer = customerRepository.findByUserAccount(userAccount);
		BettingGroup bettingGroup= bettingGroupRepository.findByUserAccount(userAccountManagement.findByUsername(bettingGroupEmail).get());
		customer.addBettingGroup(bettingGroup); //TODO Falls der Customer schonmal gekickt wurde, kann er nicht nochmal hinzugefügt werden
		customerRepository.save(customer);
	}

	public void createCustomer(UserAccount userAccount) {

	}
}
