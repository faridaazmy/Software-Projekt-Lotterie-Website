package kickstart.user.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.salespointframework.useraccount.UserAccount;
import kickstart.user.service.UserService;
import kickstart.user.service.CustomerService;
import kickstart.user.service.BettingGroupService;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class CustomerToBettingGroupTest {

	@Autowired
	private UserService userService;

	@Autowired
	private CustomerService customerService;

	@Autowired
	private BettingGroupService bettingGroupService;

	private Customer customer;
	private BettingGroup bettingGroup;
	private CustomerToBettingGroup customerToBettingGroup;

	@BeforeEach
	public void setUp() {
		String uniqueUsername = "user" + System.currentTimeMillis();
		String uniqueCustomerEmail = "customer" + System.currentTimeMillis() + "@example.com";
		String uniqueBettingGroupEmail = "bettingGroup" + System.currentTimeMillis() + "@example.com";

		UserAccount customerAccount = userService.createUser(new UserForm(uniqueUsername, "password", uniqueCustomerEmail, Role.CUSTOMER));
		UserAccount bettingGroupAccount = userService.createUser(new UserForm("bettingGroup" + System.currentTimeMillis(), "password", uniqueBettingGroupEmail, Role.BETTING_GROUP));

		customer = customerService.createCustomer(customerAccount);
		bettingGroup = bettingGroupService.createBettingGroup(bettingGroupAccount);

		customerToBettingGroup = new CustomerToBettingGroup(customer, bettingGroup);
	}

	@Test
	public void testWarnMemberAndRemoveMember() {
		for (int i = 0; i < 10; i++) {
			customerToBettingGroup.warnMember();
		}

		assertTrue(customerToBettingGroup.isWasKicked());
		assertEquals(10, customerToBettingGroup.getWarnings());
	}

	@Test
	public void testWarnMemberBeforeKicked() {
		customerToBettingGroup.warnMember();
		customerToBettingGroup.warnMember();
		customerToBettingGroup.warnMember();

		assertFalse(customerToBettingGroup.isWasKicked());
		assertEquals(3, customerToBettingGroup.getWarnings());
	}

	@Test
	public void testRemoveMember() {
		customerToBettingGroup.removeMember();
		assertTrue(customerToBettingGroup.isWasKicked());
	}
}



