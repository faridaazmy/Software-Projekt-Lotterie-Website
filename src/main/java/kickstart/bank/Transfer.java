package kickstart.bank;

import kickstart.user.data.Consumer;
import lombok.Getter;

import java.time.LocalDateTime;
@Getter
public class Transfer {
	private Consumer sender;
	private String details;
	private LocalDateTime date;
	private double amount;
	public Transfer(Consumer sender, String details, LocalDateTime date, double amount) {
		this.sender = sender;
		this.details = details;
		this.date = date;
		this.amount = amount;

	}

	public Consumer getSender() {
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
