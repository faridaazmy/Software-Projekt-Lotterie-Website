package kickstart.user.controller;

import kickstart.user.service.CustomerService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class CustomerController {
	private CustomerService customerService;

	@PostMapping("/groups/join")
	public String joinBettingGroup(String bettingGroupEmail){


		return "welcome";
	}
}
