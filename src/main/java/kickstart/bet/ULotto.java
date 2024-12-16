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
public class ULotto extends UBet{
	/**
	 * Die vom Benutzer gewählten oder generierten Lottozahlen.
	 */
	private int[] details = null;

	private int win = 0;

	/**
	 * Die eindeutige Kennung des Benutzers, der diesen ULotto-Eintrag erstellt hat.
	 */

	private int weeks =0;

	public ULotto(Lotto lotto, int[] details, Consumer consumer) {
		super(lotto, consumer, "LOTTO "+ lotto.getEndDate().toString() + " " + details[0] + " ," + details[1] + " ," + details[2] + " ," + details[3] + " ," + details[4] + " ," + details[5] + " ," + details[6]);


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
