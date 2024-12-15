package kickstart.bet;

import jakarta.persistence.*;
import kickstart.user.data.Consumer;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.salespointframework.catalog.Product;
import org.springframework.boot.autoconfigure.web.WebProperties;

@Inheritance(strategy= InheritanceType.TABLE_PER_CLASS)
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
	private Product original;

	@ManyToOne
	@JoinColumn(name = "consumer_id")
	private Consumer consumer;

	private String title;

	private boolean isPayed;


	public UBet(Product original, Consumer consumer ,String title) {
		this.title = title;
		this.original = original;
		this.consumer = consumer;
		this.isPayed = false;
	}
}
