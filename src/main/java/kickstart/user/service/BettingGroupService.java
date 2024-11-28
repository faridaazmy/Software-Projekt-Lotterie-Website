package kickstart.user.service;

import kickstart.user.data.BettingGroup;
import kickstart.user.data.Customer;
import kickstart.user.repository.BettingGroupRepository;
import kickstart.user.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BettingGroupService {

	private final BettingGroupRepository bettingGroupRepository;
	private final CustomerRepository customerRepository;
	private final UserAccountManagement userAccountManagement;

	public void removeMembers(String bettingGroupEmail, UserAccount userAccount) {
		BettingGroup bettingGroup = bettingGroupRepository.findByUserAccount(userAccountManagement.findByUsername(bettingGroupEmail).get());
		Customer customer = customerRepository.findByUserAccount(userAccount);
		bettingGroup.removeMember(customer);
		bettingGroupRepository.save(bettingGroup);
	}

	public BettingGroup createBettingGroup(UserAccount userAccount) {
		BettingGroup bettingGroup = new BettingGroup(userAccount);
		return bettingGroupRepository.save(bettingGroup);
	}

	public List<BettingGroup> findAll() {
		return bettingGroupRepository.findAll();
	}

    public void warnMember(String name, Long id) {
		//TODO
		BettingGroup bettingGroup = bettingGroupRepository.findByUserAccount(userAccountManagement.findByUsername(name).get());
		bettingGroup.warnMember(customerRepository.findById(id).get());

		bettingGroupRepository.save(bettingGroup).getMembers().stream().forEach(cb -> System.out.println(cb.getWarnings()));
    }

	public void kickMember(String name, Long id) {
		//TODO
		BettingGroup bettingGroup = bettingGroupRepository.findByUserAccount(userAccountManagement.findByUsername(name).get());
		bettingGroup.removeMember(customerRepository.findById(id).get());

		bettingGroupRepository.save(bettingGroup).getMembers().stream().forEach(cb -> System.out.println(cb.isWasKicked()));
	}
}

