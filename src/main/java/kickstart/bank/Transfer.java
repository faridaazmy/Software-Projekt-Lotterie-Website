package kickstart.bank;

import jakarta.persistence.*;
import kickstart.user.data.Consumer;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.salespointframework.useraccount.UserAccount;

import java.time.LocalDateTime;
@Getter
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Transfer {

	@Id
	@GeneratedValue
	private Long ID;

	@ManyToOne
	@JoinColumn
	private UserAccount sender;
	private String details;
	private LocalDateTime date;
	private double amount;

	public void setSender(UserAccount sender) {
		this.sender = sender;
	}

	public Transfer(UserAccount sender, String details, LocalDateTime date, double amount) {
		this.sender = sender;
		this.details = details;
		this.date = date;
		this.amount = amount;

	}

	public UserAccount getSender() {
		return sender;
	}

	public double getAmount() {
		return amount;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public String getDetails() {
		return details;

	}
}
