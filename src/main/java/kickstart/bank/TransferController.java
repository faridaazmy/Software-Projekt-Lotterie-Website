package kickstart.bank;

import kickstart.user.data.Customer;
import kickstart.user.repository.CustomerRepository;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

import kickstart.user.data.Consumer;

@Controller
public class TransferController {

	private final UserAccountManagement userAccountManagement;
	private final CustomerRepository customerRepository;

    public TransferController(UserAccountManagement userAccountManagement, CustomerRepository customerRepository) {
        this.userAccountManagement = userAccountManagement;
        this.customerRepository = customerRepository;
    }

	@PostMapping(path ="/customerTransfer")
	public String makeWithdrawal(@RequestParam double amount, @RequestParam String details, Model model){
		//String customer_username = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
		//model.addAttribute("userName", SecurityContextHolder.getContext().getAuthentication().getName());

		Consumer consumer = new Customer(null);
		if (consumer == null){
			throw new NullPointerException("Consumer can't be null");
		}

		if(amount <= 0){
			model.addAttribute("error", "Amount can't be negative");
			return "customerTransfer";
		}

		if (amount> consumer.getBalance()){
			model.addAttribute("error", "Amount can't be greater than balance");
			return "customerTransfer";
		}
		consumer.withdraw(amount);

		//Transfer transfer = new Transfer(Consumer, "withdrawal made", LocalDateTime.now(), amount);
		return "customerTransfer";
	}

	@GetMapping(path ="/customerTransfer")
	public String showTransferPage(Model model) {
		//String username = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
		model.addAttribute("userName", SecurityContextHolder.getContext().getAuthentication().getName());

		/*Optional<Customer> customerOpt = Optional.ofNullable(customerRepository.findByUserAccount(userAccountManagement.findByUsername(username).get()));
		if (customerOpt.isPresent()) {
			Customer customer = customerOpt.get();
			model.addAttribute("user", customer);
			model.addAttribute("balance", customer.getBalance());
		}*/
		return "customerTransfer"; // This refers to the customerTransfer.html file in templates folder
	}
/*
	@GetMapping("/transfer-history")
	public String showTransferHistory(Model model) {
		Transfer[] transfers = CompanyAccount.getTransferHistoryByConsumer();
		Arrays.sort(transfers, (t1, t2) -> t2.getDate().compareTo(t1.getDate()));
		model.addAttribute("transferArray", transfers);
		return "transfer-history";
	}

 */
}
