package kickstart.BetTest;

import kickstart.bet.SoccerBet;
import kickstart.bet.USoccerBet;
import kickstart.user.data.Consumer;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class USoccerBetTest {

    @Test
    void testUSoccerBetConstructor() {
        // Arrange
        SoccerBet soccerBet = mock(SoccerBet.class);
        when(soccerBet.getHomeTeamPrice()).thenReturn(2.0);
        when(soccerBet.getDrawPrice()).thenReturn(3.0);
        when(soccerBet.getAwayTeamPrice()).thenReturn(4.0);
        when(soccerBet.getJsonId()).thenReturn("123");

        double moneyBet = 10.0;
        int bet = 1;
        Consumer consumer = mock(Consumer.class);

        // Act
        USoccerBet uSoccerBet = new USoccerBet(moneyBet, soccerBet, bet, consumer);

        // Assert
        assertEquals(10.0, uSoccerBet.getMoneyBet());
        assertEquals(1, uSoccerBet.getBet());
        assertEquals("123", uSoccerBet.getJsonId());
        assertEquals(20.0, uSoccerBet.getWin()); 
    }

    @Test
    void testSetAndGetMoneyBet() {
        // Arrange
        USoccerBet uSoccerBet = new USoccerBet();
        double moneyBet = 20.0;

        // Act
        uSoccerBet.setMoneyBet(moneyBet);

        // Assert
        assertEquals(moneyBet, uSoccerBet.getMoneyBet());
    }

    @Test
    void testSetAndGetBet() {
        // Arrange
        USoccerBet uSoccerBet = new USoccerBet();
        int bet = 2;

        // Act
        uSoccerBet.setBet(bet);

        // Assert
        assertEquals(bet, uSoccerBet.getBet());
    }

    @Test
    void testSetAndGetJsonId() {
        // Arrange
        USoccerBet uSoccerBet = new USoccerBet();
        String jsonId = "456";

        // Act
        uSoccerBet.setJsonId(jsonId);

        // Assert
        assertEquals(jsonId, uSoccerBet.getJsonId());
    }

    @Test
    void testWinCalculation() {
        // Arrange
        SoccerBet soccerBet = mock(SoccerBet.class);
        when(soccerBet.getHomeTeamPrice()).thenReturn(2.5);
        when(soccerBet.getDrawPrice()).thenReturn(3.0);
        when(soccerBet.getAwayTeamPrice()).thenReturn(4.0);

        double moneyBet = 15.0;
        int bet = 1; 
        Consumer consumer = mock(Consumer.class);

        // Act
        USoccerBet uSoccerBet = new USoccerBet(moneyBet, soccerBet, bet, consumer);

        // Assert
        assertEquals(37.5, uSoccerBet.getWin()); 
    }
}
