package kickstart.user.controller;

import jakarta.validation.Valid;
import kickstart.user.data.Customer;
import kickstart.user.data.UserForm;
import kickstart.user.service.UserService;
import lombok.AllArgsConstructor;
import org.salespointframework.useraccount.UserAccount;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@Controller
public class UserController {

	private final UserService userService;

	/*@GetMapping(path="/")
	public String getIndex() {
		System.out.println(SecurityContextHolder.getContext().getAuthentication().getName());
		return "welcome";
	}

	 */

	@GetMapping(path = "/login")
	public String login() {
		return "login";
	}

	@GetMapping(path="/register")
	public String register(Model model) {

		UserForm user = new UserForm();
		model.addAttribute("userForm", user);

		return "register";
	}

	@PostMapping("/register")
	public String registerNew(@Valid @ModelAttribute("userForm") UserForm userForm, Errors result) {

		System.out.println(userForm);

		System.out.println(userService.createUser(userForm));

		if (result.hasErrors()) {
			return "register";
		}

		return "redirect:/";
	}


	@PutMapping("/user")
	public String updateUser(@Valid UserForm form, Errors result) {
		return "/";
	}

//	public static Optional<Customer> findCustomerBySession(UserAccount userAccount, CustomerRepository customerRepository) {
//		return customerRepository.findByUserAccount(userAccount);
//	}
}

