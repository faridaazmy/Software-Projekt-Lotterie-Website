package kickstart.BetTest;

import kickstart.bet.SoccerBet;
import kickstart.bet.USoccerBet;
import kickstart.user.data.Consumer;
import org.javamoney.moneta.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class UBetTest {

	private USoccerBet bet;
	private Consumer consumer;
	private SoccerBet soccerBet;


	@BeforeEach
	void setUp() {
		soccerBet = new SoccerBet("123", "TEAM1", "TEAM2", 1,2,1.5,"2025-01-12T00:11:39Z","soccer");
		consumer = mock(Consumer.class);
		bet = new USoccerBet(2, soccerBet, 1,consumer );
	}

	@Test
	void getID() {

	}

	@Test
	void getOriginal() {
		assertEquals(soccerBet,bet.getOriginal());
	}

	@Test
	void getConsumer() {
		assertEquals(consumer,bet.getConsumer());
	}

	@Test
	void getTitle() {
		assertEquals("TEAM1 Vs. TEAM2 Wetteinsatz 2.0 Status: Offen",bet.getTitle());
	}

	@Test
	void getWin() {
		assertEquals(2.0, bet.getWin());
	}

	@Test
	void setID() {
	}

	@Test
	void setOriginal() {
		SoccerBet soccerBet2 = mock(SoccerBet.class);
		bet.setOriginal(soccerBet2);
		assertEquals(soccerBet2, bet.getOriginal());
	}

	@Test
	void setConsumer() {
		Consumer consumer2 = mock(Consumer.class);
		bet.setConsumer(consumer2);
		assertEquals(consumer2,bet.getConsumer());
	}

	@Test
	void setTitle() {
		bet.setTitle("TEST");
		assertEquals("TEST",bet.getTitle());
	}

	@Test
	void setWin() {
		bet.setWin(1);
		assertEquals(1, bet.getWin());
	}
}