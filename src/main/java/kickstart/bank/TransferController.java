package kickstart.bank;

import kickstart.user.data.Consumer;
import kickstart.user.repository.CustomerRepository;
import kickstart.user.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Controller
public class TransferController {
	private final UserAccountManagement userAccountManagement;
	private final TransferService transferService;
	private final CustomerRepository customerRepository;
	private final ConsumerService consumerService;
	private final CompanyAccountService companyAccountService;
	private final CouponService couponService;



	@PostMapping(path = "/customerTransferWithdrawal")
	public String makeWithdrawal(@RequestParam double amount, Model model) {

		String consumerUsername = SecurityContextHolder.getContext().getAuthentication().getName();

		if (consumerUsername == null) {
			model.addAttribute("error", "Customer is not found");
			showTransferPage(model);
			return "customerTransfer";
		}

		String result = transferService.processWithdrawal(amount, consumerUsername, model);



		if ("error".equals(result)) {
			//transferService.TransferPage(customer, model);
			showTransferPage(model);
			return "customerTransfer";
		}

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

		Consumer consumer;

		// Fetch user account by username
		Optional<UserAccount> userAccountOpt = userAccountManagement.findByUsername(customerUsername);
		if (userAccountOpt.isPresent()) {
			UserAccount userAccount = userAccountOpt.get();

			// Add user email to the model
			model.addAttribute("userEmail", userAccount.getEmail());

			// Initialize customer if not already set

			// If customer not found, simulate customer initialization
			consumer = consumerService.getConsumer(customerUsername);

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
		transferService.TransferPage(consumer, model);
		transferService.transferHistoryTable(model, customerUsername);

		return "customerTransfer";
	}


	@PostMapping(path = "/customerTransferCoupon")
	public String redeemCoupon(@RequestParam String couponCode, Model model) {

		String consumerUsername = SecurityContextHolder.getContext().getAuthentication().getName();
		Optional<Coupon> coupon = couponService.getCoupon(couponCode);

		if (coupon.isEmpty() || coupon.get().isRedeemed()) {
			model.addAttribute("error", "Ungültiger Gutscheincode.");
			showTransferPage(model);
			return "redirect:/customerTransfer"; // Redirect to the transfer page with error message
		}



		//transferService.processDeposit((coupon.getValue()), model ,consumerUsername);
		String result = couponService.oneTimeCode(consumerUsername, model, couponCode);

		if ("error".equals(result)) {
			showTransferPage(model);
			model.addAttribute("error", "Ungültiger oder bereits eingelöster Gutscheincode.");
			return "redirect:/customerTransfer";
		}

//		boolean result = couponService.oneTimeCode(sender, couponCode);
//		if (!result) {
//			model.addAttribute("error", "Ungültiger oder bereits eingelöster Gutscheincode.");
//			return "redirect:/customerTransfer"; // Redirect to the transfer page with error message
//		}
		return "redirect:/customerTransfer";
	}

//	@GetMapping(path = "/customerTransferCouponDisplay")
//	public String showCoupon(Model model) {
//		Optional<Coupon> welcomeCoupon = couponService.getCoupon("WELCOME10");
//
//		model.addAttribute("welcomeCoupon", welcomeCoupon);
//		return "customerTransfer";
//	}

	@GetMapping(path = "/customerTransferCoupon")
	public String showCoupons(Model model) {
		List<Coupon> coupons = couponService.getAllCoupons();
		model.addAttribute("couponsArray", coupons); // Add coupons to the model
		return "customerTransfer"; // Return the view name (Thymeleaf template)
	}

}