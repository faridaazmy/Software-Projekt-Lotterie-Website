package kickstart.user;

public class CompanyProfile extends RegisteredUser{

	private Role role;

	public CompanyProfile(String username, String password, String email, Role role) {
		super(username, password, email);
		this.role = role;
	}
}
