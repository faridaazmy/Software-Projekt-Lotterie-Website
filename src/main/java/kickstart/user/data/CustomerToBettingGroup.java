package kickstart.user.data;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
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
	private int warnings = 0;
	private String memberPassword;
	private boolean wasKicked;


	public CustomerToBettingGroup(Customer customer, BettingGroup bettingGroup) {
		this.memberPassword = ""+((int)(Math.random() * 8032 + 1000));
		this.customer = customer;
		this.bettingGroup = bettingGroup;
		wasKicked = false;
	}

	public void warnMember(){
		this.warnings++;
		if (this.warnings>=10){
			this.removeMember();
		}
	}

	public void removeMember(){
		this.wasKicked = true;
	}

}


