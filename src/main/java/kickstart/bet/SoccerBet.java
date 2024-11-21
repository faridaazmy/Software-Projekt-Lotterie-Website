package kickstart.bet;

import jakarta.persistence.*;
import lombok.*;
import org.javamoney.moneta.Money;

import java.time.LocalDateTime;

@NoArgsConstructor
@Setter
@Getter

@Entity
public final class SoccerBet extends Bet {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String jsonId;
	private String homeTeam = null;
	private String awayTeam = null;
	private double homeTeamPrice;
	private double awayTeamPrice;
	private double drawPrice;
	private String commenceTime = null; //ISO8601 Form | für Datum anzeigen -> Date.from(Instant.parse(commence_time))
	private LocalDateTime localCommenceTime;
	private String sportKey = null;
	int result;
	//HashMap<String, USoccerBet> USoccerMap = new HashMap<>();
	//double[] quotas;

	public SoccerBet(String id, String homeTeam, String awayTeam, double homeTeamPrice, double awayTeamPrice, double drawPrice, String commenceTime, String sportKey) {
		super(id, Money.of(1.5, "EUR"), null);
		this.jsonId = id;
		this.homeTeam = homeTeam;
		this.awayTeam = awayTeam;
		this.homeTeamPrice = homeTeamPrice;
		this.awayTeamPrice = awayTeamPrice;
		this.drawPrice = drawPrice;
		this.commenceTime = commenceTime;
		this.sportKey = sportKey;
		//this.quotas = new double[]{homeTeamPrice, drawPrice, awayTeamPrice};
	}
	/*
	public void ended(int[] lotteryDrawing) {
		setActive(false);
		for (String UserID : USoccerMap.keySet()) {
			USoccerBet soccerbet = USoccerMap.get(UserID);
			if (soccerbet.bet == result) {
				soccerbet.win(soccerbet.moneyBet.multiply(quotas[soccerbet.bet]));
			}
		}
	}*/
}