package bet;

import org.javamoney.moneta.Money;

import javax.swing.*;
import java.time.LocalDateTime;

public class SoccerBet extends Bet {
	int[] quotas = null;
	int result;

	public SoccerBet(int[] quotas, String name, LocalDateTime startDate, LocalDateTime endDate) {
		super(name, null, startDate, endDate);
		this.quotas = quotas;

	}

	public int[] getQuotas(){
		return quotas;
	}

	public int getResult(){return result;}
}
