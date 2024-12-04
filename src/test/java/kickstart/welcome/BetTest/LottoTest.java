package kickstart.welcome.BetTest;

import org.javamoney.moneta.Money;
import org.junit.jupiter.api.Test;

import kickstart.bet.Lotto;
import kickstart.bet.ULotto;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class LottoTest {

	@Test
	void testCreateULotto() {
		Lotto lotto = new Lotto(Money.of(5, "EUR"), Money.of(1000, "EUR"), "TestLotto", LocalDateTime.now().plusDays(1));
		int[] details = {1, 2, 3, 4, 5, 6, 7};
		//lotto.createULotto(details, "user1");
		assertTrue(lotto.getULottos().containsKey("user1"));
		assertArrayEquals(details, lotto.getULottos().get("user1").getDetails());
	}

	@Test
	void testEnded() {
		Lotto lotto = new Lotto(Money.of(5, "EUR"), Money.of(1000, "EUR"), "TestLotto", LocalDateTime.now().plusDays(1));
		int[] userNumbers = {1, 2, 3, 4, 5, 6, 7};
		int[] winningNumbers = {1, 2, 3, 4, 5, 6, 7};
		//lotto.createULotto(userNumbers, "user1");

		lotto.ended(winningNumbers);

		ULotto uLotto = lotto.getULottos().get("user1");
		//muss noch checken ob geld acount gutgeschrieben wird
		assertNotNull(uLotto);
	}
}
