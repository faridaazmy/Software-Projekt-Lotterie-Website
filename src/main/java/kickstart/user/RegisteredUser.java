package kickstart.user;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor

	public class RegisteredUser implements User {
		private String username;
		private String password;
		private String email;


		@Override
		public void changeUsername() {
			// Methode ist noch leer
		}

		@Override
		public String getUsername() {
			// Methode ist noch leer
			return null;
		}

		@Override
		public String getEmail() {
			// Methode ist noch leer
			return null;
		}

		@Override
		public String getPassword() {
			// Methode ist noch leer
			return null;
		}
	}


