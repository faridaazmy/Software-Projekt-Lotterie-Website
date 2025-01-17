package kickstart.user.data;

import kickstart.bet.UBet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CBGToBetTest {

	private CustomerToBettingGroup mockCustomerToBettingGroup;
	private UBet mockUBet;
	private CBGToBet cbgToBet;

	@BeforeEach
	void setUp() {
		mockCustomerToBettingGroup = mock(CustomerToBettingGroup.class);
		mockUBet = mock(UBet.class);
		cbgToBet = new CBGToBet(mockCustomerToBettingGroup, mockUBet, 2);
	}

	@Test
	void testCBGToBetCreation() {
		assertNotNull(cbgToBet);
		assertEquals(mockCustomerToBettingGroup, cbgToBet.getCustomerToBettingGroup());
		assertEquals(mockUBet, cbgToBet.getUBet());
		assertEquals(2, cbgToBet.getLeverage());
	}

	@Test
	void testSetLeverage() {
		cbgToBet.setLeverage(3);
		assertEquals(3, cbgToBet.getLeverage());
	}

	@Test
	void testSetCustomerToBettingGroup() {
		CustomerToBettingGroup newCustomerToBettingGroup = mock(CustomerToBettingGroup.class);
		cbgToBet.setCustomerToBettingGroup(newCustomerToBettingGroup);
		assertEquals(newCustomerToBettingGroup, cbgToBet.getCustomerToBettingGroup());
	}

	@Test
	void testSetUBet() {
		UBet newUBet = mock(UBet.class);
		cbgToBet.setUBet(newUBet);
		assertEquals(newUBet, cbgToBet.getUBet());
	}
}





