package Bank;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Arrays;

@RestController
public class TransferController {
	@PostMapping
	public void makeWithdrawal(@PathVariable Long id, @RequestParam double amount, @RequestParam String details){
		//get consumer id Consumer.getId();
		if (Consumer == null){
			throw new NullPointerException("Consumer can't be null");
		}

		if(amount <= 0){
			throw new IllegalArgumentException("Amount can't be negative");
		}

		if (amount> Consumer.getBalance()){
			throw new IllegalArgumentException("Amount can't be greater than balance");
		}
		Consumer.withdraw(amount);

		//Transfer transfer = new Transfer(Consumer, "withdrawal made", LocalDateTime.now(), amount);

	}

	@PostMapping
	public Transfer[] transferHistoryList() {
		Transfer[] transfers = CompanyAccount.getTransferHistoryByConsumer();
		Arrays.sort(transfers, (t1, t2) -> t2.getDate().compareTo(t1.getDate()));
		return transfers;
	}
}
