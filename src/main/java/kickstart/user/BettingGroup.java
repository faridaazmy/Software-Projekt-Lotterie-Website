package kickstart.user;

import java.util.ArrayList;
import java.util.List;

public class BettingGroup extends Consumer{
	private List<Customer> members = new ArrayList<>();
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

