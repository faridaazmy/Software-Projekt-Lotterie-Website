package bet;

import org.javamoney.moneta.Money;

import javax.money.Monetary;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Lotto extends Bet {
	Money jackpot = null;
	HashMap<String,ULotto> ULottoMap = new HashMap<>();



	public Lotto(Money price, Money jackpot, String name, LocalDateTime startDate, LocalDateTime endDate) {
		super(name, price, startDate, endDate);
		this.jackpot = jackpot;
	}

	public void createULotto(int[] details,String UserID){
		ULottoMap.put(UserID, new ULotto(this,details, UserID));
	}

	public Money getJackpot(){
		return jackpot;
	}

	public void ended(int[] lotteryDrawing){
		setActive(false);
		for (String UserID:ULottoMap.keySet()){
			ULotto bet = ULottoMap.get(UserID);
			if (Arrays.equals(bet.getDetails(), lotteryDrawing)){
				bet.win();
			}
		}
	}
}
