package kickstart.bet;

import jakarta.persistence.*;
import kickstart.bank.Transfer;
import kickstart.user.data.Consumer;
import kickstart.user.service.ConsumerService;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.salespointframework.useraccount.UserAccount;

import javax.money.MonetaryAmount;

import kickstart.bank.CompanyAccountService;

import java.time.LocalDateTime;

/**
 * Repräsentiert einen benutzerspezifischen Lotterieeintrag (ULotto), der zu einem bestimmten Lotto gehört.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
public class ULotto {

	private CompanyAccountService companyAccountService;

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
	@ManyToOne
	@JoinColumn
	private Consumer User = null;

	private int weeks =0;

	public ULotto(Lotto lotto, int[] details, Consumer User) {
		this.lotto = lotto;
		this.User = User;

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
		Transfer tranfer = new Transfer(User,"lol",LocalDateTime.now(), winAmount.signum());
		companyAccountService.save(tranfer);
	}

}
