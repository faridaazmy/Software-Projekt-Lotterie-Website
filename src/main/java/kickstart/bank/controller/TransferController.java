package kickstart.bank.controller;

import kickstart.bank.data.Coupon;
import kickstart.bank.service.CouponService;
import kickstart.bank.service.TransferService;
import kickstart.user.data.Consumer;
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
	private final ConsumerService consumerService;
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

		} else {
			// Handle user account not found
			model.addAttribute("error", "User account not found");
			return "customerTransfer";
		}

		// Populate balance and transfer history
		transferService.TransferPage(consumer, model);
		transferService.transferHistoryTable(model, customerUsername);
		couponService.showCoupon(model);

		return "customerTransfer";
	}


	@PostMapping(path = "/customerTransferCoupon")
	public String redeemCoupon(@RequestParam String couponCode, Model model) {

		String consumerUsername = SecurityContextHolder.getContext().getAuthentication().getName();
		List<Coupon> coupon = couponService.getCoupon(couponCode);

		if (coupon.isEmpty() || coupon.get(0).isRedeemed()) {
			model.addAttribute("error", "Ungültiger Gutscheincode.");
			showTransferPage(model);
			return "redirect:/customerTransfer";
		}

		String redeemCoupon = couponService.oneTimeCode(consumerUsername, model, couponCode);

		if ("error".equals(redeemCoupon)) {
			showTransferPage(model);
			model.addAttribute("error", "Ungültiger oder bereits eingelöster Gutscheincode.");
			return "redirect:/customerTransfer";
		}

		return "redirect:/customerTransfer";
	}


}