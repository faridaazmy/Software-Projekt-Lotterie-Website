package kickstart.welcome.BetTest;

import kickstart.bet.Lotto;
import kickstart.bet.ULotto;
import org.javamoney.moneta.Money;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ULottoTest {

	@Test
	void testGenerateRandomDetails() {
		Lotto lotto = new Lotto();
		ULotto uLotto = new ULotto(lotto, null, "user1");
		assertNotNull(uLotto.getDetails());
		assertEquals(7, uLotto.getDetails().length); // 6 numbers + 1 super number
	}

	@Test
	void testWinMethod() {
		Lotto lotto = new Lotto();
		ULotto uLotto = new ULotto(lotto, new int[]{1, 2, 3, 4, 5, 6, 7}, "user1");
		Money winAmount = Money.of(100, "EUR");
		uLotto.win(winAmount);
		//muss noch checken ob geld acount gutgeschrieben wird
	}
}
