package kickstart.user.service;

import kickstart.user.data.UserForm;
import lombok.AllArgsConstructor;
import org.salespointframework.core.SalespointRepository;
import org.salespointframework.useraccount.Password;
import org.salespointframework.useraccount.Role;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {

	private final UserAccountManagement userAccountManagement;
	private final CustomerService customerService;
	private final BettingGroupService bettingGroupService;

	public UserAccount createUser(UserForm user) {
		System.out.println(user.getRole());
		return userAccountManagement.create(user.getName(), Password.UnencryptedPassword.of(user.getPassword()), user.getEmail(), Role.of(user.getRole().getRole()));

	}




}