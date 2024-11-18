package kickstart.user.data;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@ToString
public enum Role {
	EMPLOYEE("EMPLOYEE"),
	ADMIN("ADMIN"),
	CUSTOMER("CUSTOMER"),
	BETTING_GROUP("BETTING_GROUP");

	private final String role;
	Role(String role){
		this.role = "ROLE_" + role;
	}

//	public void setRole(){
//
//	}
}
