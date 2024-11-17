package kickstart.user.data;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@IdClass(CustomerBettingGroupID.class)
public class CustomerToBettingGroup {

	@Id
	@ManyToOne
	@JoinColumn(name="customer_id", referencedColumnName = "id")
	private Customer customer;
	@Id
	@ManyToOne
	@JoinColumn(name="bettingGroup_id", referencedColumnName = "id")
	private BettingGroup bettingGroup;
	private int warnings;
	private String memberPassword;


}


