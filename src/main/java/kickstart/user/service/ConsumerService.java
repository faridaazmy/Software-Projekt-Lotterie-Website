package kickstart.user.service;

import kickstart.bank.CompanyAccountService;
import kickstart.user.data.Consumer;
import kickstart.user.data.Role;
import kickstart.user.repository.BettingGroupRepository;
import kickstart.user.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class ConsumerService {

	private final BettingGroupRepository bettingGroupRepository;
	private final CustomerRepository customerRepository;
	private final UserAccountManagement userAccountManagement;
	private final CompanyAccountService companyAccountService;

	public Consumer getConsumer(String username){
		Consumer ret;
		UserAccount userAccount = userAccountManagement.findByUsername(username).get();
		if (Role.BETTING_GROUP.getRole().equals(userAccount.getRoles().stream().findFirst().get().getName())){
			ret = bettingGroupRepository.findByUserAccount(userAccount);

		}else{

			ret = customerRepository.findByUserAccount(userAccount);

		}

		ret.setBalance(companyAccountService.balanceOfSender(ret));

		return ret;
	}
}
