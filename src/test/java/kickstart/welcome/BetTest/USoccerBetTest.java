package kickstart.welcome.BetTest;

import kickstart.bet.SoccerBet;
import kickstart.bet.USoccerBet;
import kickstart.user.data.Consumer;
import org.javamoney.moneta.Money;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class USoccerBetTest {

	@Test
	void testUSoccerBetConstructor() {
		SoccerBet soccerBet = new SoccerBet();
		Money moneyBet = Money.of(10, "EUR");
		int bet = 1;
		Consumer consumer = null;

		USoccerBet uSoccerBet = new USoccerBet(moneyBet, soccerBet, bet, consumer);

		assertEquals(soccerBet, uSoccerBet.getSoccerbet());
		assertEquals(moneyBet, uSoccerBet.getMoneyBet());
		assertEquals(bet, uSoccerBet.getBet());
	}

	@Test
	void testSetAndGetMoneyBet() {
		USoccerBet uSoccerBet = new USoccerBet();
		Money moneyBet = Money.of(20, "EUR");

		uSoccerBet.setMoneyBet(moneyBet);

		assertEquals(moneyBet, uSoccerBet.getMoneyBet());
	}

	@Test
	void testSetAndGetSoccerBet() {
		USoccerBet uSoccerBet = new USoccerBet();
		SoccerBet soccerBet = new SoccerBet();

		uSoccerBet.setSoccerbet(soccerBet);

		assertEquals(soccerBet, uSoccerBet.getSoccerbet());
	}

	@Test
	void testSetAndGetBet() {
		USoccerBet uSoccerBet = new USoccerBet();
		int bet = 2;

		uSoccerBet.setBet(bet);

		assertEquals(bet, uSoccerBet.getBet());
	}
/*
	@Test
	void testWinMethod() {
		USoccerBet uSoccerBet = new USoccerBet();
		Money winAmount = Money.of(50, "EUR");

		uSoccerBet.win(winAmount);

		// Hier könnte eine Logik hinzugefügt werden, um zu prüfen, ob der Gewinn richtig verarbeitet wurde.
		// Da die Methode aktuell keine Wirkung hat, wird hier nichts weiter getestet.
	}*/
}
