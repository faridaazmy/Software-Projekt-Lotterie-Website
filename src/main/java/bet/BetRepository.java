package bet;

import org.salespointframework.catalog.Catalog;


interface BetRepository extends Catalog<Bet> {

	public BetRepository() {
		super();
	}

	Bet[] bets = null;


	public void addBet(){
		String url = 


	}

	public void removeBet(){

	}

	public Bet[] getBets(){
		return bets;
	}

	public void updateBet(){

	}
}
