package kickstart.bet;

import org.javamoney.moneta.Money;

public class USoccerBet {
	Money moneyBet = null;
	SoccerBet soccerbet = null;
	int bet;
	int win=0;

	public USoccerBet(Money moneyBet, SoccerBet soccerbet, int bet) {
		this.soccerbet = soccerbet;
		this.moneyBet = moneyBet;
		this.bet = bet;
	}

	public void win(Money winAmount) {
		//apply user winAmount
	}
}