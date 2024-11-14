package kickstart.user.data;

import jakarta.persistence.ManyToMany;

import java.util.ArrayList;
import java.util.List;

//@Entity
public class BettingGroup extends Consumer {

	@ManyToMany
	private List<Customer> members = new ArrayList<>();

	public BettingGroup(){
		super();
	}
	public BettingGroup(String username, String password, String email){
		super(username, password, email);
	}

	public void distributeMemberPassword() {

	}

	public void warnMember(Customer customer_to_warn) {

	}

	public void removeMember(Customer customer_to_remove) {
		members.remove(customer_to_remove);
	}
}

