package kickstart.user.data;

import jakarta.persistence.*;
import kickstart.bank.Transfer;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.salespointframework.useraccount.UserAccount;
import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@MappedSuperclass
public abstract class Consumer {
	private double balance = 0.0;
	private double payoutAmount = 0.0;

	@Id
	@GeneratedValue
	private Long ID;

	@Setter
	@OneToOne
	private UserAccount userAccount;

	public Consumer(UserAccount userAccount) {
		this.userAccount = userAccount;
	}

	public void deposit(double balance) {
		this.balance += balance;
	}

	public void withdraw(double balance) {
		//payoutAmount = balance;
		this.balance -=balance;
	}
}

