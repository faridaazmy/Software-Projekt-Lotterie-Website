package kickstart.user.data;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

//@Entity
public class Customer extends Consumer {

	@ManyToMany
	@JoinTable(
		name="group_members",
		joinColumns = @JoinColumn(name="customer_id"),
		inverseJoinColumns = @JoinColumn(name="betting_group_id")
	)
	private List<BettingGroup> community;

	public Customer(){
		super();
	}
	public Customer(String username, String password, String email){
		super(username, password, email);
	}

	public void addBettingGroup(BettingGroup group) {
		community.add(group);
	}

	public void changeGroupPortion(BettingGroup group, double newPortion) {

	}
}

