package bet;

import javax.money.Monetary;

public class Lotto extends Bet {
	Monetary cost = null;
	Monetary jackpot = null;


	public Lotto(Monetary cost, Monetary jackpot){
		this.cost = cost;
		this.jackpot = jackpot;
	}

	public Monetary getCost(){
		return cost;
	}

	public Monetary getJackpot(){
		return jackpot;
	}
}
