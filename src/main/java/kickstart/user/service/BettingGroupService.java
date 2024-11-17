package kickstart.user.service;

import kickstart.user.data.BettingGroup;
import kickstart.user.data.Customer;
import kickstart.user.repository.BettingGroupRepository;
import kickstart.user.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.salespointframework.useraccount.UserAccount;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class BettingGroupService {

	private final BettingGroupRepository bettingGroupRepository;
	private final CustomerRepository customerRepository;

	public void removeMembers(String bettingGroupEmail, UserAccount userAccount) {
		BettingGroup bettingGroup = bettingGroupRepository.findByEmail(bettingGroupEmail);
		Customer customer = customerRepository.findByUserAccount(userAccount);
		bettingGroup.removeMember(customer);
		bettingGroupRepository.save(bettingGroup);
	}
}
