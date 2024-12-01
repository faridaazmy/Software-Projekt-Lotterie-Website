package kickstart.user.data;


import lombok.*;

@ToString
@NoArgsConstructor
@Getter
@Setter
/**
 * Klasse zur Erstellung eines neuen Users
 */
public class UserForm {

	private String name;
	private String password;
	private String email;
	private Role role;

	public UserForm(String name, String password, String email, Role role) {
		this.name = name;
		this.password = password;
		this.email = email;
		this.role = role;
	}
}

