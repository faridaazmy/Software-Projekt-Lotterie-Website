package kickstart.bet;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.javamoney.moneta.Money;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Repräsentiert ein Lotto-Spiel, welches eine Art von Wette (Bet) ist.
 * Lotto ermöglicht es Benutzern, an einer Lotterie teilzunehmen, indem sie individuelle Einträge erstellen,
 * und überprüft die Ergebnisse mit einer Lotterieziehung, um Gewinner zu bestimmen.
 */
@NoArgsConstructor
@Setter
@Getter
@Entity
@ToString
public class Lotto extends Bet {

	/**
	 * Eine Map, die alle Benutzereinträge (ULotto) für dieses Lotto enthält.
	 * Schlüssel: UserID (String)
	 * Wert: ULotto-Objekt
	 */
	private Money jackpot = Money.of(0, "EUR");

	private List<Integer> winningNumbers = new ArrayList<>();

	private boolean testing;
	/**
	 * Konstruktor für ein Lotto-Objekt.
	 *
	 * @param price    Der Preis für die Teilnahme am Lotto.
	 * @param jackpot  Der Jackpot-Gewinn für dieses Lotto.
	 * @param name     Der Name des Lottos.
	 * @param endDate  Das Enddatum und die Endzeit des Lottos.
	 */
	public Lotto(Money price, Money jackpot, String name, LocalDateTime endDate) {
		super(name, price, endDate);
		this.jackpot = jackpot;
		testing = false;
	}

}
