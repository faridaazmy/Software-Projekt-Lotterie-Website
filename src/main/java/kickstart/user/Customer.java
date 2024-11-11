package kickstart.user;
import java.util.ArrayList;
import java.util.List;


public class Customer extends Consumer {

	private List<BettingGroup> community = new ArrayList<>();

	public Customer(String username, String password, String email){
		super(username, password, email);
	}

	public void addBettingGroup(BettingGroup new_community) {
		community.add(new_community);
	}

	public void changeGroupPortion() {

	}
}

