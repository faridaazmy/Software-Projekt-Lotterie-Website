package kickstart.bet;

import jakarta.persistence.*;
import lombok.*;
import org.javamoney.moneta.Money;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@NoArgsConstructor
@Setter
@Getter
@Entity
public final class SoccerBet extends Bet {

	@OneToMany(mappedBy="soccerbet")
	@MapKey(name = "UserID")
	private Map<String,USoccerBet> USoccerMap = new HashMap<>();

	private String jsonId;
	private String homeTeam;
	private String awayTeam;
	private double homeTeamPrice;
	private double awayTeamPrice;
	private double drawPrice;
	private String commenceTime; //ISO8601 Form | für Datum anzeigen -> Date.from(Instant.parse(commence_time))
	private LocalDateTime localCommenceTime;
	private String sportKey;
	int result;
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

	public void ended(int[] lotteryDrawing) {
		setActive(false);
		for (String UserID : USoccerMap.keySet()) {
			USoccerBet soccerbet = USoccerMap.get(UserID);
			if (soccerbet.bet == result) {
				soccerbet.win(soccerbet.moneyBet.multiply(quotas[soccerbet.bet]));
			}
		}
	}
}