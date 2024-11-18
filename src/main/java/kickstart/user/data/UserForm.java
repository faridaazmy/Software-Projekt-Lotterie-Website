package kickstart.user.data;


import lombok.*;

@ToString
@NoArgsConstructor
@Getter
@Setter
public class UserForm {

	private String name;
	private String password;
	private String email;
	private Role role;


	public UserForm(String name, String password, String email) {
		this.name = name;
		this.password = password;
		this.email = email;
	}
}

