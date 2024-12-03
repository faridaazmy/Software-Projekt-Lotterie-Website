package kickstart.bank;

import jakarta.persistence.*;
import kickstart.user.data.Consumer;
import kickstart.user.data.Customer;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.salespointframework.useraccount.UserAccount;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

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
	private Customer sender;
	private String details;
	private LocalDateTime date;
	private double amount;
	public String formattedDate;
	public String formattedAmount;

	public Transfer(Customer sender, String details, LocalDateTime date, double amount) {
		this.sender = sender;
		this.details = details;
		this.date = date;
		this.amount = amount;
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM");
		formattedDate = date.format(formatter);

		NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.GERMANY);
		formattedAmount = currencyFormatter.format(amount);
	}

	public Customer getSender() {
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
