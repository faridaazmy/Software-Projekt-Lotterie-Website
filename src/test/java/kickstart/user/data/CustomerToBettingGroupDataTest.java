package kickstart.user.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class CustomerToBettingGroupDataTest {

	private Customer customer;
	private BettingGroup bettingGroup;
	private CustomerToBettingGroup customerToBettingGroup;

	@BeforeEach
	public void setUp() {
		customer = new Customer();
		bettingGroup = new BettingGroup();
		customerToBettingGroup = new CustomerToBettingGroup(customer, bettingGroup);
	}

	@Test
	public void testInitialWarnings() {
		assertEquals(0, customerToBettingGroup.getWarnings());
	}

	@Test
	public void testWarnMember() {
		customerToBettingGroup.warnMember();
		assertEquals(1, customerToBettingGroup.getWarnings());
	}

	@Test
	public void testWarnMemberTenTimes() {
		for (int i = 0; i < 10; i++) {
			customerToBettingGroup.warnMember();
		}
		assertEquals(10, customerToBettingGroup.getWarnings());
		assertTrue(customerToBettingGroup.isWasKicked());
	}

	@Test
	public void testRemoveMember() {
		customerToBettingGroup.removeMember();
		assertTrue(customerToBettingGroup.isWasKicked());
	}
/*
	@Test
	public void testMemberPasswordIsGenerated() {
		assertNotNull(customerToBettingGroup.getMemberPassword());
		assertFalse(customerToBettingGroup.getMemberPassword().isEmpty());
	}
 */
}
