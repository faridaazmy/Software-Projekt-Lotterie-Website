package kickstart.user.data;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.NoArgsConstructor;
import org.salespointframework.useraccount.UserAccount;

import java.util.HashSet;
import java.util.Set;

@NoArgsConstructor
@Entity
public class BettingGroup extends Consumer {
	@ManyToMany
	private Set<Customer> members = new HashSet<>();

	public BettingGroup(UserAccount userAccount) {
		super(userAccount);
	}

	public Set<Customer> getMembers(){
		return members == null ? new HashSet<>() : members;
	}

	public void distributeMemberPassword() {

	}

	public void warnMember(Customer customer_to_warn) {

	}

	public void removeMember(Customer customer_to_remove) {
		members.remove(customer_to_remove);
	}
}

