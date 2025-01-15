package kickstart.bank.data;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import jakarta.persistence.Id;
import lombok.Setter;

import java.text.NumberFormat;
import java.util.Locale;

@Getter
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Coupon {

	@GeneratedValue
	@Id
	private Long id;
	private String code;
	private double value;
	@Getter
	@Setter
	private boolean redeemed;
	public String formattedValue;

	public Coupon(String code, double value, boolean redeemed) {
		this.code = code;
		this.value = value;
		this.redeemed = redeemed;
		NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.GERMANY);
		formattedValue = currencyFormatter.format(value);
	}

}
