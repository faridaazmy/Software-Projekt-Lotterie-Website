package kickstart.BetTest;

import kickstart.bet.Lotto;
import org.javamoney.moneta.Money;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class LottoTest {

    private Lotto lotto;

    @BeforeEach
    public void setUp() {
        Money price = Money.of(10, "EUR");
        Money jackpot = Money.of(1000000, "EUR");
        String name = "Mega Lotto";
        LocalDateTime endDate = LocalDateTime.now().plusDays(7); // End date is 7 days from now
        lotto = new Lotto(price, jackpot, name, endDate);
    }

    @Test
    void testLottoInitialization() {
        assertNotNull(lotto);
        assertEquals("Mega Lotto", lotto.getName());
        assertEquals(Money.of(1000000, "EUR"), lotto.getJackpot());
        assertNotNull(lotto.getEndDate());
        assertTrue(lotto.getEndDate().isAfter(LocalDateTime.now()));
    }

    @Test
    void testSetWinningNumbers() {
        lotto.setWinningNumbers(List.of(1, 2, 3, 4, 5, 6));

        assertEquals(List.of(1, 2, 3, 4, 5, 6), lotto.getWinningNumbers());
    }

    @Test
    void testJackpotUpdate() {
        Money newJackpot = Money.of(2000000, "EUR");
        lotto.setJackpot(newJackpot);

        assertEquals(newJackpot, lotto.getJackpot());
    }
}
