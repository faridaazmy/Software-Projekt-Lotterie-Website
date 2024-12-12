package kickstart.bet;

import jakarta.persistence.*;
import kickstart.user.data.Consumer;
import lombok.*;
import org.javamoney.moneta.Money;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

/**
 * Repräsentiert eine Fußballwette (SoccerBet), bei der Benutzer auf das Ergebnis eines Fußballspiels wetten können.
 * Diese Klasse verwaltet die Details des Spiels und die Benutzerwetten.
 */
@NoArgsConstructor
@Setter
@Getter
@Entity
public final class SoccerBet extends Bet {

	/**
	 * Map, die die Benutzerwetten (USoccerBet) für diese Fußballwette speichert.
	 * Key: UserID (String)
	 * Value: USoccerBet-Objekt
	 */
	@OneToMany(mappedBy = "soccerbet")
	@MapKey(name = "consumer")
	private Map<Consumer, USoccerBet> USoccerMap = new HashMap<>();


	private String jsonId;

	private String homeTeam;

	private String awayTeam;

	private double homeTeamPrice;

	private double awayTeamPrice;

	private double drawPrice;

	/**
	 * Anstoßzeit im ISO8601-Format.
	 */
	private String commenceTime;

	/**
	 * Anstoßzeit im lokalen Datumsformat.
	 */
	private LocalDateTime localCommenceTime;

	/**
	 * Der Sportartenschlüssel (z. B. "soccer").
	 */
	private String sportKey;

	/**
	 * Das Spielergebnis. Mögliche Werte:
	 * 0 = Unentschieden, 1 = Sieg Heimteam, 2 = Sieg Auswärtsteam.
	 */
	private int result;

	/**
	 * Array der Quoten in der Reihenfolge: [Heimteam, Unentschieden, Auswärtsteam].
	 */
	private double[] quotas;

	public SoccerBet(String id, String homeTeam, String awayTeam, double homeTeamPrice, double awayTeamPrice, double drawPrice, String commenceTime, String sportKey) {
		super(id, Money.of(1.5, "EUR"), null);
		this.jsonId = id;
		this.homeTeam = homeTeam;
		this.awayTeam = awayTeam;
		this.homeTeamPrice = homeTeamPrice;
		this.awayTeamPrice = awayTeamPrice;
		this.drawPrice = drawPrice;
		this.commenceTime = commenceTime;
		this.localCommenceTime = LocalDateTime.parse(commenceTime, DateTimeFormatter.ISO_DATE_TIME);
		this.sportKey = sportKey;
		this.quotas = new double[]{homeTeamPrice, drawPrice, awayTeamPrice};
	}

	/**
	 * Beendet die Wette und berechnet die Gewinne für alle Benutzerwetten basierend auf dem Spielergebnis.
	 *
	 * @param lotteryDrawing Nicht verwendet in dieser Implementierung, aber erforderlich durch die Vererbung.
	 */
	/*public void ended(int[] lotteryDrawing) {
		setActive(false);

		for (Consumer consumer : USoccerMap.keySet()) {
			USoccerBet soccerbet = USoccerMap.get(consumer);

			if (soccerbet.getBet() == result) {
				soccerbet.win(soccerbet.getMoneyBet().multiply(quotas[soccerbet.getBet()]));
			}
		}
	}*/
}
