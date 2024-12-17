package kickstart.user.data;

import jakarta.persistence.*;
import kickstart.bet.Bet;
import kickstart.bet.UBet;
import kickstart.bet.USoccerBet;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter @Setter
public class CBGToBet {
    @GeneratedValue
    @Id
    private Long ID;
    @ManyToOne
    private CustomerToBettingGroup customerToBettingGroup;
    @ManyToOne
	@JoinColumn(name="UBet")
    private UBet uBet;
    private int leverage = 1;

	public CBGToBet(CustomerToBettingGroup cbg, UBet uBet, int leverage) {
		this.customerToBettingGroup = cbg;
		this.uBet = uBet;
		this.leverage = leverage;

	}
}