package kickstart.bet;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.money.MonetaryAmount;

/**
 * Repräsentiert einen benutzerspezifischen Lotterieeintrag (ULotto), der zu einem bestimmten Lotto gehört.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
public class ULotto {

	/**
	 * Eindeutige ID für den ULotto-Eintrag.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long ID;

	/**
	 * Referenz auf das zugehörige Lotto.
	 */
	@ManyToOne
	@JoinColumn(name = "lotto_id")
	private Lotto lotto;

	/**
	 * Die vom Benutzer gewählten oder generierten Lottozahlen.
	 */
	private int[] details = null;

	/**
	 * Die eindeutige Kennung des Benutzers, der diesen ULotto-Eintrag erstellt hat.
	 */
	private String UserID = null;

	public ULotto(Lotto lotto, int[] details, String UserID) {
		this.lotto = lotto;
		this.UserID = UserID;

		// Generiert Zufallszahlen, falls keine angegeben sind
		if (details == null) {
			this.details = new int[]{
					(int) (Math.random() * 50),
					(int) (Math.random() * 50),
					(int) (Math.random() * 50),
					(int) (Math.random() * 50),
					(int) (Math.random() * 50),
					(int) (Math.random() * 50),
					(int) (Math.random() * 10)
			};
		} else {
			this.details = details;
		}
	}

	/**
	 * Gibt die vom Benutzer gewählten Lottozahlen zurück.
	 *
	 * @return Ein Array mit den Lottozahlen.
	 */
	public int[] getDetails() {
		return details;
	}

	/**
	 * Verarbeitet den Gewinnbetrag für diesen ULotto-Eintrag.
	 *
	 * @param winAmount Der gewonnene Betrag, der dem Benutzer gutgeschrieben werden soll.
	 */
	public void win(MonetaryAmount winAmount) {
		// Logik zur Verarbeitung des Gewinnbetrags für den Benutzer implementieren
		// (z. B. Hinzufügen des Betrags zu einem Benutzerkonto)
	}
}
