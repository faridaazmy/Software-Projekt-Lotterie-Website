package kickstart.bet;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.javamoney.moneta.Money;

@NoArgsConstructor
@Getter
@Setter
@Entity

public class USoccerBet {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long ID;

	Money moneyBet = null;
	@ManyToOne
	SoccerBet soccerbet = null;
	int bet;
	int win=0;

	String UserID;

	public USoccerBet(Money moneyBet, SoccerBet soccerbet, int bet) {
		this.soccerbet = soccerbet;
		this.moneyBet = moneyBet;
		this.bet = bet;
	}

	public void win(Money winAmount) {
		//apply user winAmount
	}
}