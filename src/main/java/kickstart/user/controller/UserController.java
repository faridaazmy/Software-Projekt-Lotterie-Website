package kickstart.user.controller;

import jakarta.validation.Valid;
import kickstart.bank.service.CompanyAccountService;
import kickstart.user.data.BettingGroup;
import kickstart.user.data.Customer;
import kickstart.user.data.Role;
import kickstart.user.data.UserForm;
import kickstart.user.repository.BettingGroupRepository;
import kickstart.user.repository.CustomerRepository;
import kickstart.user.service.BettingGroupService;
import kickstart.user.service.ConsumerService;
import kickstart.user.service.CustomerService;
import kickstart.user.service.UserService;
import lombok.AllArgsConstructor;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.NoSuchElementException;
import java.util.Objects;

@AllArgsConstructor
@Controller
public class UserController {

	private final UserService userService;
	private final BettingGroupService bettingGroupService;
	private final CustomerService customerService;
	private final UserAccountManagement userAccountManagement;
	private final ConsumerService consumerService;
	private final CompanyAccountService companyAccountService;

	@GetMapping(path="/test")
	public String getIndex() {
		System.out.println(((Principal) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getName());

		return "welcome";
	}


	@GetMapping(path = "/login")
	public String loginPage() {
		return "login";
	}

	@GetMapping(path="/register")
	public String registerPage(Model model) {

		UserForm user = new UserForm();
		model.addAttribute("userForm", user);

		return "register";
	}

	@PostMapping("/register")
	public String register(@Valid @ModelAttribute("userForm") UserForm userForm, Errors result, @RequestParam String referralName) {
		 for(Customer customer : customerService.findAll()) {
			 if(customer.getUserAccount().getUsername().equals(userForm.getName())) {
				 result.rejectValue("name", "error.userForm", "Name bereits vergeben");
				 return "register";
			 }
		 }
		for(Customer customer : customerService.findAll()) {
			if(customer.getUserAccount().getEmail().equals(userForm.getEmail())) {
				result.rejectValue("email", "error.userForm", "Email bereits vergeben");
				return "register";
			}
		}
		for(BettingGroup bettingGroup: bettingGroupService.findAll()) {
			if(bettingGroup.getUserAccount().getUsername().equals(userForm.getName())) {
				result.rejectValue("name", "error.userForm", "Name bereits vergeben");
				return "register";
			}
		}
		for(BettingGroup bettingGroup : bettingGroupService.findAll()) {
			if(bettingGroup.getUserAccount().getEmail().equals(userForm.getEmail())) {
				result.rejectValue("email", "error.userForm", "Email bereits vergeben");
				return "register";
			}
		}
		UserAccount userAccount = userService.createUser(userForm);
		Customer customer = new Customer();

		switch (userForm.getRole()){
			case Role.CUSTOMER:
				customer = customerService.createCustomer(userAccount);

				break;
			case Role.BETTING_GROUP:
				bettingGroupService.createBettingGroup(userAccount);
				break;
			default:
				return "register";
		}


		if (result.hasErrors()) {
			return "register";
		}


		if(!Objects.equals(referralName, "")) {
			try{
				customerService.findByUsername(referralName);
			}catch (NoSuchElementException e){return "redirect:/login";}

			if (userForm.getRole() == Role.CUSTOMER) {
				companyAccountService.deposit(customerService.findByUsername(referralName), 20);
				companyAccountService.deposit(customer, 10);
			}
		}


		return "redirect:/login";
	}

	@GetMapping("/konto")
	public String kontoPage(Model model){
//		userService.getUser(username);
		model.addAttribute("user",consumerService.getConsumer(SecurityContextHolder.getContext().getAuthentication().getName()));
		return "kontoPage";
	}

	@GetMapping("/gewinngemeinschaft")
	public String gewinngemeinschaft(){
		return "gewinngemeinschaft";
	}

	@PutMapping("/user")
	public String updateUser(@Valid UserForm form, Errors result) {
		return "/";
	}



//	public static Optional<Customer> findCustomerBySession(UserAccount userAccount, CustomerRepository customerRepository) {
//		return customerRepository.findByUserAccount(userAccount);
//	}
}

