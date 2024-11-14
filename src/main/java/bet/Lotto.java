package bet;

import org.javamoney.moneta.Money;

import javax.money.Monetary;
import java.time.LocalDateTime;

public class Lotto extends Bet {
	Money jackpot = null;


	public Lotto(Money price, Money jackpot, String name, LocalDateTime startDate, LocalDateTime endDate) {
		super(name, price, startDate, endDate);
		this.jackpot = jackpot;
	}



	public Money getJackpot(){
		return jackpot;
	}
}
