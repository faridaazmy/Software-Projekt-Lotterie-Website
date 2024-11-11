package kickstart.user;


public abstract class RegisteredUser implements User {
	private String username;
	private String password;
	private String email;

	public RegisteredUser(String username, String password, String email) {
		this.username = username;
		this.password = password;
		this.email = email;
	}

	@Override
	public void changeUsername() {

	}

	@Override
	public String getUsername() {

		return username;
	}

	@Override
	public String getEmail() {

		return email;
	}

	@Override
	public String getPassword() {

		return password;
	}
}


