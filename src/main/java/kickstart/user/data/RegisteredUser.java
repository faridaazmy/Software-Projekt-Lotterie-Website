package kickstart.user.data;

import jakarta.persistence.*;
import org.salespointframework.useraccount.UserAccount;

//@Entity
//@MappedSuperclass
public abstract class RegisteredUser {
//	@JoinColumn(name)
//	@OneToOne
//	private UserAccount userAccount;
	public RegisteredUser(String username, String password, String email) {
	}
	public RegisteredUser(){

	}
}
