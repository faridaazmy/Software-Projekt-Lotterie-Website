package kickstart.bet;

import jakarta.persistence.*;
import kickstart.bank.Transfer;
import kickstart.user.data.Consumer;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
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
	@JoinColumn(name = "consumer_id")
	private Consumer consumer;

	private int weeks =0;

	public ULotto(Lotto lotto, int[] details, Consumer consumer) {
		this.lotto = lotto;
		this.consumer = consumer;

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
}
