package kickstart.user.data;

public class CompanyProfile extends UserForm {

	private Role role;

	public CompanyProfile(String username, String password, String email, Role role) {
		super(username, password, email, role);
		this.role = role;
	}
}
