package kickstart.welcome.BetTest;

import kickstart.bet.SoccerBet;
import kickstart.bet.USoccerBet;
import org.javamoney.moneta.Money;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SoccerBetTest {

	@Test
	void testConstructor() {
		SoccerBet soccerBet = new SoccerBet("id1", "Team A", "Team B", 1.5, 2.5, 3.0, "2023-12-01T15:00:00", "soccer");
		assertEquals("id1", soccerBet.getJsonId());
		assertEquals("Team A", soccerBet.getHomeTeam());
		assertEquals("Team B", soccerBet.getAwayTeam());
		assertEquals(1.5, soccerBet.getHomeTeamPrice());
		assertEquals(2.5, soccerBet.getAwayTeamPrice());
		assertEquals(3.0, soccerBet.getDrawPrice());
	}

	@Test
	void testEnded() {
		SoccerBet soccerBet = new SoccerBet("id1", "Team A", "Team B", 1.5, 2.5, 3.0, "2023-12-01T15:00:00", "soccer");
		soccerBet.setResult(1);
		USoccerBet userBet = new USoccerBet(Money.of(100, "EUR"), soccerBet, 1); // User bets on home team
		soccerBet.getUSoccerMap().put("user1", userBet);

		soccerBet.ended(null);
		assertEquals(150, userBet.getWin());
	}
}
