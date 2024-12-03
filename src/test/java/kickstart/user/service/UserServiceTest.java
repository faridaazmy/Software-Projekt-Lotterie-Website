package kickstart.user.service;

import kickstart.user.data.UserForm;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.salespointframework.useraccount.Password;
import org.salespointframework.useraccount.Role;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class UserServiceTest {

	private UserService userService;

	@Mock
	private UserAccountManagement userAccountManagement;
	private CustomerService customerService;
	private BettingGroupService bettingGroupService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		userService = new UserService(userAccountManagement, customerService, bettingGroupService);
	}

	/*void testCreateUser() {

		UserForm userForm = new UserForm("testuser", "testpassword", "test@example.com", (Role) Role.of("ROLE_USER"));
		UserAccount mockUserAccount = mock(UserAccount.class);
		when(userAccountManagement.create(
			eq("testuser"),
			eq(Password.UnencryptedPassword.of("testpassword")),
			eq("test@example.com"),
			eq(Role.of("ROLE_USER"))
		)).thenReturn(mockUserAccount);
}*/
}









