package kickstart.bank;

import kickstart.user.data.Customer;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import kickstart.user.data.Consumer;

@RestController
public class TransferController {
	@PostMapping
	public void makeWithdrawal(@PathVariable Long id, @RequestParam double amount, @RequestParam String details){
		//get consumer id Consumer.getId();
		// @Autowired Consumer consumer;
		Consumer consumer = new Customer(null);
		if (consumer == null){
			throw new NullPointerException("Consumer can't be null");
		}

		if(amount <= 0){
			throw new IllegalArgumentException("Amount can't be negative");
		}

		if (amount> consumer.getBalance()){
			throw new IllegalArgumentException("Amount can't be greater than balance");
		}
		consumer.withdraw(amount);

		//Transfer transfer = new Transfer(Consumer, "withdrawal made", LocalDateTime.now(), amount);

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
