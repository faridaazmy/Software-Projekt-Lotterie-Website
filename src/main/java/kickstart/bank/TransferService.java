package kickstart.bank;

import jakarta.transaction.Transactional;
import kickstart.user.data.Consumer;
import kickstart.user.data.Customer;
import kickstart.user.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

@Service
public class TransferService {
	private final CustomerRepository customerRepository;
	private final CompanyAccountService companyAccountService;
	private Consumer sender;

	public TransferService(CustomerRepository customerRepository, CompanyAccountService companyAccountService) {
		this.customerRepository = customerRepository;
		this.companyAccountService = companyAccountService;
	}

	// a. Validation: check if required amount is greater than consumer balance (return error)
	@Transactional
	public String processWithdrawal(double amount, Consumer sender, Model model) {
		if (amount <= 0) {
			model.addAttribute("error", "Amount can't be negative");
			return "error";
		}
		if (amount > companyAccountService.balanceOfSender(sender)) {
			model.addAttribute("error", "Amount can't be greater than balance");
			return "error";
		}

		// b. Call consumer.withdraw(amount): i. Reduce consumer balance
		companyAccountService.balanceOfSender(sender);

		// ii. Add in accountancy transaction with amount
		Transfer withdrawal = new Transfer((Customer) sender, "Withdrawal", LocalDateTime.now(), -amount);

		// c. Call companyAccount.save(Transfer): Pass transfer class with amount, current date and details
		companyAccountService.save(withdrawal);
		return "success";
	}

	@Transactional
	public String processDeposit(double amount, Consumer sender, Model model) {
		if (amount <= 0) {
			model.addAttribute("error", "Amount can't be negative");
			return "error";
		}

		// ii.	Add in accountancy transaction with amount
		Transfer deposit = new Transfer((Customer) sender, "Deposit", LocalDateTime.now(), amount);
		//c. Call companyAccount.save(Transfer):
		//i. Pass transfer class with amount, current date and details
		companyAccountService.balanceOfSender(sender);
		companyAccountService.save(deposit);
		return "redirect:/customerTransfer";
	}





	public void TransferPage(Customer customer, Model model) {
		// Format the balance and add to model
		NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.GERMANY);
		String formattedBalance = currencyFormatter.format(companyAccountService.balanceOfSender(sender));
		model.addAttribute("balance", formattedBalance);
	}

	public void populateTransferHistory(Model model) {
		// c. Transfer Table Display:
		// i. Get List of Transfer from CompanyAccount.GetTransferHistoryByConsumer() which returns a Transfer[] Array
		List<Transfer> transfers = companyAccountService.findAll();

		// ii. Sort Transfer[] Date Desc
		transfers.sort((t1, t2) -> t2.getDate().compareTo(t1.getDate()));

		// iii. Iterate on the Transfer[] and use it to build the table (HTML implementation)
		model.addAttribute("transferArray", transfers);
	}
}
