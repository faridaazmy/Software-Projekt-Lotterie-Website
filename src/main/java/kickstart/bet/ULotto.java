package kickstart.bet;

import jakarta.persistence.*;
import kickstart.user.data.Consumer;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.format.DateTimeFormatter;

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

	private double win = 0;

	/**
	 * Die eindeutige Kennung des Benutzers, der diesen ULotto-Eintrag erstellt hat.
	 */

	private int weeks =0;

	public ULotto(Lotto lotto, int[] details, Consumer consumer,int weeks) {
		super(lotto, consumer, "LOTTO: "+ lotto.getEndDate().format(DateTimeFormatter.ofPattern("dd-MM-yy")) + " " + details[0] + " | " + details[1] + " | " + details[2] + " | " + details[3] + " | " + details[4] + " | " + details[5] + " | " + details[6] + " STATUS: OFFEN" );
		this.weeks = weeks;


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
