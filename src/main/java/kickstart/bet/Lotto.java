package kickstart.bet;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.javamoney.moneta.Money;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Repräsentiert ein Lotto-Spiel, welches eine Art von Wette (Bet) ist.
 * Lotto ermöglicht es Benutzern, an einer Lotterie teilzunehmen, indem sie individuelle Einträge erstellen,
 * und überprüft die Ergebnisse mit einer Lotterieziehung, um Gewinner zu bestimmen.
 */
@NoArgsConstructor
@Setter
@Getter
@Entity
public class Lotto extends Bet {

	/**
	 * Eine Map, die alle Benutzereinträge (ULotto) für dieses Lotto enthält.
	 * Schlüssel: UserID (String)
	 * Wert: ULotto-Objekt
	 */
	@OneToMany(mappedBy = "lotto")
	@MapKey(name = "UserID")
	private Map<String, ULotto> uLottos = new HashMap<>();

	private Money jackpot = Money.of(0, "EUR");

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
	}

	/**
	 * Erstellt einen benutzerspezifischen Lotterieeintrag (ULotto) und verknüpft ihn mit diesem Lotto.
	 *
	 * @param details Ein Array von Ganzzahlen, das die vom Benutzer gewählten Lottozahlen darstellt.
	 * @param UserID  Die eindeutige Kennung des Benutzers, der den Eintrag erstellt.
	 */
	public void createULotto(int[] details, String UserID) {
		uLottos.put(UserID, new ULotto(this, details, UserID));
	}

	/**
	 * Beendet das Lotto und bewertet die Ergebnisse basierend auf der angegebenen Lotterieziehung.
	 * Aktualisiert den Status jedes ULotto-Eintrags und berechnet die Gewinne.
	 *
	 * @param lotteryDrawing Ein Array von Ganzzahlen, das die Gewinnzahlen der Lotterie darstellt.
	 */
	public void ended(int[] lotteryDrawing) {
		setActive(false); // Markiert das Lotto als inaktiv

		// Bewertet jeden Benutzereintrag
		for (String UserID : uLottos.keySet()) {
			ULotto bet = uLottos.get(UserID);
			int[] details = bet.getDetails();
			int correct = 0;
			boolean superCorrect = false;

			// Überprüft die Übereinstimmung der Zahlen
			for (int i = 0; i < 6; i++) {
				if (details[i] == lotteryDrawing[i]) {
					correct++;
				}
			}
			if (details[6] == lotteryDrawing[6]) {
				superCorrect = true;
			}

			Money win = null;
			// Berechnet die Gewinne basierend auf der Anzahl richtiger Zahlen
			switch (correct) {
				case 2:
					win = Money.of(3, "EUR");
					break;
				case 3:
					win = Money.of(6, "EUR");
					break;
				case 4:
					win = Money.of(50, "EUR");
					break;
				case 5:
					win = Money.of(5000, "EUR");
					break;
				case 6:
					win = Money.of(8000000, "EUR");
					break;
				default:
					win = Money.of(0, "EUR");
			}

			// Verdoppelt den Gewinn, falls die Superzahl korrekt ist
			if (superCorrect) {
				bet.win(win.multiply(2));
			} else {
				bet.win(win);
			}
		}
	}
}
