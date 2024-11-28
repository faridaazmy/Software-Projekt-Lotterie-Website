package kickstart.user.data;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.salespointframework.useraccount.UserAccount;

import java.util.HashSet;
import java.util.Set;

@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Entity
public class BettingGroup extends Consumer {

	@OneToMany
	@EqualsAndHashCode.Exclude
	private Set<CustomerToBettingGroup> members = new HashSet<>();

	public BettingGroup(UserAccount userAccount) {
		super(userAccount);
	}

	public Set<CustomerToBettingGroup> getMembers(){
		return members == null ? new HashSet<>() : members;
	}

	public void addMember(CustomerToBettingGroup member) {
		if(members == null) {
			members = new HashSet<>();
		}
		members.add(member);
	}

	public void distributeMemberPassword() {

	}

	public void warnMember(Customer customerToWarn) {
		for (CustomerToBettingGroup customerToBettingGroup : members) {
			if (customerToBettingGroup.getCustomer().getID().equals(customerToWarn.getID())) {
				customerToBettingGroup.warnMember();
				break;
			}
		}
	}

	public void removeMember(Customer customerToRemove) {
		for (CustomerToBettingGroup customerToBettingGroup : members) {
			if (customerToBettingGroup.getCustomer().getID().equals(customerToRemove.getID())) {
//				customerToBettingGroup.removeMember();
				break;
			}
		}
	}
}

