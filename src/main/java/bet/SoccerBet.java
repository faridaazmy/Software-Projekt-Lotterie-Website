package bet;

import javax.swing.*;
import java.time.LocalDateTime;

public class SoccerBet extends Bet {
	int[] quotas = null;

	public SoccerBet(int[] quotas){
		this.quotas = quotas;
	}

	public int[] getQuotas(){
		return quotas;
	}
}
