package kickstart.BetTest;

import kickstart.bet.Lotto;
import kickstart.bet.ULotto;
import kickstart.user.data.Consumer;
import org.javamoney.moneta.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import java.time.LocalDateTime;

class ULottoTest {

    private Lotto lotto;
    private Consumer consumer;

    @BeforeEach
	void setUp() {
		
		consumer = mock(Consumer.class);
		lotto = new Lotto(Money.of(10, "EUR"), Money.of(1000, "EUR"), "Lotto1", LocalDateTime.now().plusDays(5));
	}

    @Test
    void testULottoConstructorWithDetails() {
        
        int[] details = {1, 2, 3, 4, 5, 6, 7};

        
        ULotto uLotto = new ULotto(lotto, details, consumer, 2);

        
        assertNotNull(uLotto);

        
        assertArrayEquals(details, uLotto.getDetails());
        assertEquals(consumer, uLotto.getConsumer());
        assertEquals(2, uLotto.getWeeks()); 
    }

/* 	@Test
	void testULottoConstructorWithoutDetails() {
		
		ULotto uLotto = new ULotto(lotto, null, consumer, 2);
	
		
		assertNotNull(uLotto.getDetails(), "Details should not be null");
		assertEquals(7, uLotto.getDetails().length, "Details array should have 7 elements (6 numbers and 1 super number)");
	
		
		assertTrue(uLotto.getDetails()[0] > 0, "First number should be greater than 0");
		assertTrue(uLotto.getDetails()[6] >= 0 && uLotto.getDetails()[6] < 10, "Super number should be between 0 and 9");
	
		
		assertEquals(consumer, uLotto.getConsumer());
		assertEquals(2, uLotto.getWeeks());
	} */
	
	
}
