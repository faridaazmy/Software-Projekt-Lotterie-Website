package kickstart.bank;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.text.NumberFormat;
import java.util.Locale;

@Getter
@Entity
@AllArgsConstructor
@NoArgsConstructor

public class Voucher {

	@Id
	private Long id;
	private String name;
	private double amount;
	public String formattedAmount;

	public Voucher(String name, double amount) {
		this.name = name;
		this.amount = amount;

		NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.GERMANY);
		formattedAmount = currencyFormatter.format(amount);
	}


}
