package kickstart.welcome.BetTest;

import kickstart.bet.Lotto;
import kickstart.bet.ULotto;
import kickstart.user.data.Consumer;
import org.javamoney.moneta.Money;
import org.junit.jupiter.api.Test;
import org.salespointframework.useraccount.UserAccount;

import static org.junit.jupiter.api.Assertions.*;
/*
public class ULottoTest {

	@Test
	void testULottoConstructorWithDetails() {
		Lotto lotto = new Lotto();
		int[] details = {1, 2, 3, 4, 5, 6, 7};
		Consumer userId = null ;

		ULotto uLotto = new ULotto(lotto, details, userId);

		assertEquals(lotto, uLotto.getLotto());
		assertArrayEquals(details, uLotto.getDetails());
		assertEquals(userId, uLotto.getConsumer());
	}

	@Test
	void testULottoConstructorWithoutDetails() {
		Lotto lotto = new Lotto();
		Consumer userId = null;
		ULotto uLotto = new ULotto(lotto, null, userId);

		assertEquals(lotto, uLotto.getLotto());
		assertEquals(userId, uLotto.getConsumer());
		assertNotNull(uLotto.getDetails());
		assertEquals(7, uLotto.getDetails().length); // 6 numbers + 1 super number
	}

	@Test
	void testSetAndGetDetails() {
		ULotto uLotto = new ULotto();
		int[] details = {10, 20, 30, 40, 50, 60, 70};

		uLotto.setDetails(details);

		assertArrayEquals(details, uLotto.getDetails());
	}

	@Test
	void testSetAndGetUserID() {
		ULotto uLotto = new ULotto();
		Consumer userId = null;

		assertEquals(userId, uLotto.getConsumer());
	}
}
*/