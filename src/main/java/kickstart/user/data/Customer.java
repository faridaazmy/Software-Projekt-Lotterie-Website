package kickstart.user.data;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import org.salespointframework.useraccount.UserAccount;

import java.util.HashSet;
import java.util.Set;

@NoArgsConstructor
@Entity
public class Customer extends Consumer {

	 @OneToMany
	private Set<CustomerToBettingGroup> groups = new HashSet<>();


	public Customer(UserAccount userAccount) {
		super(userAccount);
	}

	public void addBettingGroup(BettingGroup groups) {
		if(groups == null) {
			groups = new HashSet<>();
		}
		groups.add();
	}

	public void changeGroupPortion(BettingGroup group, double newPortion) {

	}
}

