package kickstart.user.controller;

import kickstart.user.service.CustomerService;
import kickstart.user.service.UserService;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Principal;


@Controller
public class CustomerController {
	private UserAccountManagement userService;
	private CustomerService customerService;


	@PostMapping("/groups/join")
	public String joinBettingGroup(String bettingGroupEmail){
		String customer_username = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();

		customerService.addBettingGroup(userService.findByUsername(customer_username).get(), bettingGroupEmail);

		return "welcome";
	}
}
