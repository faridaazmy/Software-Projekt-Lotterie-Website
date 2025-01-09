package kickstart.bet;

import jakarta.persistence.*;
import kickstart.user.data.Consumer;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.salespointframework.catalog.Product;
import org.springframework.boot.autoconfigure.web.WebProperties;

@Inheritance(strategy= InheritanceType.JOINED)
@Getter
@Setter
@Entity
@NoArgsConstructor
public abstract class UBet {
	/**
	 * Eindeutige ID für den UBet-Eintrag.
	 */
	@Id
	@GeneratedValue
	private Long ID;
	/**
	 * Referenz auf das zugehörige Oberklasse.
	 */

	@ManyToOne
	@JoinColumn(name = "original")
	private Bet original;

	@ManyToOne
	@JoinColumn(name = "consumer_id")
	private Consumer consumer;

	private String title;

	/**
	 * Der Gewinn, den der Benutzer aus dieser Wette erzielt hat (Standard ist 0).
	 */
	private double win = 0;

	public UBet(Bet original, Consumer consumer ,String title) {
		this.title = title;
		this.original = original;
		this.consumer = consumer;
	}
}
