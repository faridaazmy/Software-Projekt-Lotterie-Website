package bet;

import java.time.LocalDateTime;

public class USoccerBet {
	int moneyBet = 0;
	SoccerBet soccerbet = null;
	int bet;
	int win=0;

	public USoccerBet(int moneyBet, SoccerBet soccerbet, int bet) {
		this.soccerbet = soccerbet;
		this.moneyBet = moneyBet;
		this.bet = bet;
	}

	public int getWinningAmount() {

		if(bet==soccerbet.getResult()){
			int[] quotas = soccerbet.getQuotas();

			win=quotas[bet]*moneyBet;

			return win;
		}

		return 0;
	}
}