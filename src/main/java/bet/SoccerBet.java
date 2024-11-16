package bet;

import org.javamoney.moneta.Money;

import javax.swing.*;
import java.time.LocalDateTime;

public class SoccerBet extends Bet {
	private String id;
	private String homeTeam =null;
	private String awayTeam =null;
	private double homeTeamPrice;
	private double awayTeamPrice;
	private double drawPrice;
	private String commenceTime =null; //ISO8601 Form | für Datum anzeigen -> Date.from(Instant.parse(commence_time))
	private String sportKey =null;
	int result;

	public SoccerBet(String id, String homeTeam, String awayTeam, double homeTeamPrice, double awayTeamPrice, double drawPrice, String commenceTime, String sportKey){
		this.id = id;
		this.homeTeam = homeTeam;
		this.awayTeam = awayTeam;
		this.homeTeamPrice = homeTeamPrice;
		this.awayTeamPrice = awayTeamPrice;
		this.drawPrice = drawPrice;
		this.commenceTime = commenceTime;
		this.sportKey = sportKey;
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
}
