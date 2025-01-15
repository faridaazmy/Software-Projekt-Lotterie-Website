package kickstart.user.service;

import kickstart.bank.service.CompanyAccountService;
import kickstart.user.data.BettingGroup;
import kickstart.user.data.Consumer;
import kickstart.user.data.Customer;
import kickstart.user.data.Role;
import kickstart.user.repository.BettingGroupRepository;
import kickstart.user.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
/**
 * zur Verwaltung von Customern.
 */
public class ConsumerService {

	private final BettingGroupRepository bettingGroupRepository;
	private final CustomerRepository customerRepository;
	private final UserAccountManagement userAccountManagement;
	private final CompanyAccountService companyAccountService;

	/**
	 * Ruft einen Consumer basierend auf dem Benutzernamen ab.
	 *
	 * Unterscheidet zwischen einer BettingGroup und einem individuellen Customer (über die Rolle)
	 *
	 * @param username der Benutzername des gesuchten Consumers .
	 * @return der entsprechende Consumer, entweder eine BettingGroup} oder ein Customer
	 * @throws java.util.NoSuchElementException wenn kein Consumer für den username gefunden wird.
	 */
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

	public Consumer saveConsumer(Consumer consumer){
		Consumer ret;
		if (Role.BETTING_GROUP.getRole().equals(consumer.getUserAccount().getRoles().stream().findFirst().get().getName())){
			ret = bettingGroupRepository.save((BettingGroup) consumer);

		}else{

			ret = customerRepository.save((Customer) consumer);
		}

		return ret;
	}

}
