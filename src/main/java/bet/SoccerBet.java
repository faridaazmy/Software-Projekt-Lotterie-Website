package bet;

import org.javamoney.moneta.Money;

import javax.swing.*;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;

public class SoccerBet extends Bet {
	private String id;
	private String homeTeam =null;
	private String awayTeam =null;
	private double homeTeamPrice;
	private double awayTeamPrice;
	private double drawPrice;
	private String commenceTime =null; //ISO8601 Form | für Datum anzeigen -> Date.from(Instant.parse(commence_time))
	private LocalDateTime localCommenceTime;
	private String sportKey =null;
	int result;
	HashMap<String,USoccerBet> USoccerMap = new HashMap<>();
	double[] quotas;

	public SoccerBet(String id, String homeTeam, String awayTeam, double homeTeamPrice, double awayTeamPrice, double drawPrice, String commenceTime, String sportKey){
		super(homeTeam+" vs "+ awayTeam, null, LocalDateTime.parse(commenceTime));
		this.id = id;
		this.homeTeam = homeTeam;
		this.awayTeam = awayTeam;
		this.homeTeamPrice = homeTeamPrice;
		this.awayTeamPrice = awayTeamPrice;
		this.drawPrice = drawPrice;
		this.commenceTime = commenceTime;
		this.sportKey = sportKey;
		this.quotas = new double[]{homeTeamPrice, drawPrice, awayTeamPrice};
	}

	public void ended(int[] lotteryDrawing){
		setActive(false);
		for (String UserID:USoccerMap.keySet()){
			USoccerBet soccerbet = USoccerMap.get(UserID);
			if (soccerbet.bet==result){
				soccerbet.win(soccerbet.moneyBet.multiply(quotas[soccerbet.bet]));
			}
		}
	}

	public double[] getQuotas(){
		return quotas;
	}

	public int getResult(){return result;}

	public String getID() {
		return id;
	}
	public String getHomeTeam() {
		return homeTeam;
	}

	public String getAwayTeam() {
		return awayTeam;
	}

	public double getAwayTeamPrice() {
		return awayTeamPrice;
	}

	public double getDrawPrice() {
		return drawPrice;
	}

	public double getHomeTeamPrice() {
		return homeTeamPrice;
	}

	public String getCommenceTime() {
		return commenceTime;
	}

	public String getSportKey() {
		return sportKey;
	}
}
