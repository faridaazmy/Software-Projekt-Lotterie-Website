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
	private Money moneyBet = null;
	/**
	 * Die vom Benutzer abgegebene Wette 1 = HomeTeam 2 = Draw 3 = AwayTeam.
	 */
	private int bet;

	private String jsonId;

	/**
	 * Der Gewinn, den der Benutzer aus dieser Wette erzielt hat (Standard ist 0).
	 */
	private Money win;

	public USoccerBet(Money moneyBet, SoccerBet soccerbet, int bet, Consumer consumer) {
		super(soccerbet, consumer, soccerbet.getHomeTeam() + " Vs. " + soccerbet.getAwayTeam() + " Wetteinsatz " + moneyBet.toString() + " Status: Offen");
		this.moneyBet = moneyBet;
		this.bet = bet;
		this.jsonId = soccerbet.getJsonId();
		switch (bet) {
			case 1:
				this.win = Money.of(soccerbet.getHomeTeamPrice(), "EUR").multiply(moneyBet.getNumber());
				break;
			case 2:
				this.win = Money.of(soccerbet.getDrawPrice(), "EUR").multiply(moneyBet.getNumber());
				break;
			case 3:
				this.win = Money.of(soccerbet.getAwayTeamPrice(), "EUR").multiply(moneyBet.getNumber());
				break;
		}


	}
}
