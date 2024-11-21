package kickstart.bet;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.javamoney.moneta.Money;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

@OneToMany(mappedBy="Lotto")
private List<Bet>  = new ArrayList<>();
@NoArgsConstructor
@Setter
@Getter
@Entity
public class Lotto extends Bet {
//	HashMap<String,ULotto> ULottoMap = new HashMap<>();

	@OneToMany(mappedBy="lotto")
	private List<ULotto> uLottos = new ArrayList<>();

	/*

	public Lotto(Money price, Money jackpot, String name, LocalDateTime endDate) {

		super(name,price,endDate);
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
			int[] details = bet.getDetails();
			int correct = 0;
			boolean superCorrect = false;
			for(int i=0;i<6;i++){
				if (details[i]==lotteryDrawing[i]) {
					correct++;
				}
			}
			if (details[6]==lotteryDrawing[6]){
				superCorrect = true;
			}
			Money win=null;
			switch (correct){
				case 2:
					win=Money.of(3,"EUR");
				case 3:
					win=Money.of(6,"EUR");
				case 4:
					win=Money.of(50,"EUR");
				case 5:
					win=Money.of(5000,"EUR");
				case 6:
					win=Money.of(8000000,"EUR");
				default:
					win=Money.of(0,"EUR");

				if(superCorrect){
					bet.win(win.multiply(2));
				}
				else{bet.win(win);}
			}

		}
	}*/


}
