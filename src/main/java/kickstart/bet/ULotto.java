package kickstart.bet;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.money.MonetaryAmount;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class ULotto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long ID;


	@ManyToOne
	@JoinColumn(name = "lotto_id")
	private Lotto lotto;

	private int[] details = null;
	//private Lotto lotto = null;
	private String UserID = null;


	public ULotto(Lotto lotto, int[] details, String UserID) {
		this.lotto = lotto;
		this.UserID = UserID;
		if (details == null) {
			this.details = new int[]{(int) (Math.random() * 50), (int) (Math.random() * 50), (int) (Math.random() * 50), (int) (Math.random() * 50), (int) (Math.random() * 50), (int) (Math.random() * 50), (int) (Math.random() * 10)};
		}
		else {this.details = details;}


	}

	public int[] getDetails(){
		return details;
	}

	public void win(MonetaryAmount winAmount){
		//apply money to user
	}
}
