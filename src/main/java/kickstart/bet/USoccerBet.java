package kickstart.bet;

import jakarta.persistence.*;
import kickstart.bank.Transfer;
import kickstart.user.data.Consumer;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.javamoney.moneta.Money;

import javax.money.MonetaryAmount;
import java.time.LocalDateTime;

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
	 * Die vom Benutzer abgegebene Wette (z. B. ein Tipp auf das Ergebnis).
	 */
	private int bet;

	/**
	 * Der Gewinn, den der Benutzer aus dieser Wette erzielt hat (Standard ist 0).
	 */
	private int win = 0;

	public USoccerBet(Money moneyBet, SoccerBet soccerbet, int bet, Consumer consumer) {
		super(soccerbet, consumer,soccerbet.getHomeTeam() + " Vs. " + soccerbet.getAwayTeam() + " Bet: " + bet + " WIN/LOSS");
		this.moneyBet = moneyBet;
		this.bet = bet;
	}
}
