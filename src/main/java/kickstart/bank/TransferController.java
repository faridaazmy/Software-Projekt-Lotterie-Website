package kickstart.bank;

import kickstart.user.data.Customer;
import kickstart.user.repository.CustomerRepository;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Controller
public class TransferController {
	private final UserAccountManagement userAccountManagement;
	private final TransferService transferService;
	private final CustomerRepository customerRepository;
	private final CompanyAccountService companyAccountService;


	public TransferController(UserAccountManagement userAccountManagement, TransferService transferService, CustomerRepository customerRepository, CompanyAccountService companyAccountService) {
		this.userAccountManagement = userAccountManagement;
		this.transferService = transferService;
		this.customerRepository = customerRepository;
		this.companyAccountService = companyAccountService;
	}

	@PostMapping(path = "/customerTransferWithdrawal")
	public String makeWithdrawal(@RequestParam double amount, Model model) {

		String consumerUsername = SecurityContextHolder.getContext().getAuthentication().getName();

		if (consumerUsername == null) {
			model.addAttribute("error", "Customer is not found");
			showTransferPage(model);
			return "customerTransfer";
		}

		String result = transferService.processWithdrawal(amount, consumerUsername, model);



		/*if ("error".equals(result)) {
			transferService.TransferPage(customer, model);
			showTransferPage(model);
			return "customerTransfer";
		}*/

		return "redirect:/customerTransfer";
	}

	@PostMapping(path = "/customerTransferDeposit")
	public String makeDeposit(@RequestParam double amount, Model model) {

		String consumerUsername = SecurityContextHolder.getContext().getAuthentication().getName();

		if (consumerUsername == null) {
			model.addAttribute("error", "Customer not initialized");
			showTransferPage(model);
			return "customerTransfer";
		}

		String result = transferService.processDeposit(amount, model, consumerUsername);

		if ("error".equals(result)) {
			//transferService.TransferPage(customer, model);
			showTransferPage(model);
			return "customerTransfer";
		}

		return "redirect:/customerTransfer";
	}


	@GetMapping(path = "/customerTransfer")
	public String showTransferPage(Model model) {
		// Fetch username and user's full name
		String customerUsername = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
		String userFullName = SecurityContextHolder.getContext().getAuthentication().getName();
		model.addAttribute("userName", userFullName);

		Customer customer;

		// Fetch user account by username
		Optional<UserAccount> userAccountOpt = userAccountManagement.findByUsername(customerUsername);
		if (userAccountOpt.isPresent()) {
			UserAccount userAccount = userAccountOpt.get();

			// Add user email to the model
			model.addAttribute("userEmail", userAccount.getEmail());

			// Initialize customer if not already set

				// Use the useraccount to find customer
				Optional<Customer> optionalCustomer = Optional.ofNullable(customerRepository.findByUserAccount(userAccount));

				// If customer not found, simulate customer initialization
			customer = optionalCustomer.orElseGet(() -> new Customer(userAccount));

				// For simulation: Create new customer and initialize balance
				/*if ( companyAccountService.balanceOfSender(sender) == 0 ) {
					double initialDeposit = 4150.0;
					// customer.deposit(initialDeposit);

					// Add transaction for the initial deposit
					Transfer initDeposit = new Transfer((Customer) sender, "Deposit", LocalDateTime.now(), initialDeposit);
					companyAccountService.save(initDeposit);
				}*/

		} else {
			// Handle user account not found
			model.addAttribute("error", "User account not found");
			return "customerTransfer";
		}

		// Populate balance and transfer history
		transferService.TransferPage(customer, model);
		transferService.transferHistoryTable(model, customerUsername);

		return "customerTransfer";
	}
}
