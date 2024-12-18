package kickstart.bet;

import jakarta.persistence.Entity;
import kickstart.bank.TransferService;
import kickstart.user.data.Consumer;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.javamoney.moneta.Money;

/**
 * Repräsentiert eine spezifische Wette (USoccerBet) eines Benutzers auf ein Fußballspiel.
 * Diese Klasse enthält die Details zur Wette, den Einsatz und den potenziellen Gewinn.
 */
@NoArgsConstructor
@Getter
@Setter
@Entity
public class USoccerBet extends UBet {

	/**
	 * Der Geldbetrag, den der Benutzer auf diese Wette gesetzt hat.
	 */
	private double moneyBet;
	/**
	 * Die vom Benutzer abgegebene Wette 1 = HomeTeam 2 = Draw 3 = AwayTeam.
	 */
	private int bet;

	private String jsonId;


	public USoccerBet(double moneyBet, SoccerBet soccerbet, int bet, Consumer consumer) {
		super(soccerbet, consumer, soccerbet.getHomeTeam() + " Vs. " + soccerbet.getAwayTeam() + " Wetteinsatz " + moneyBet + " Status: Offen");
		this.moneyBet = moneyBet;
		this.bet = bet;
		this.jsonId = soccerbet.getJsonId();
		switch (bet) {
			case 1:
				super.setWin(soccerbet.getHomeTeamPrice() * moneyBet);
				break;
			case 2:
				super.setWin(soccerbet.getDrawPrice() * moneyBet);
				break;
			case 3:
				super.setWin(soccerbet.getAwayTeamPrice() * moneyBet);
				break;
		}


	}
}
