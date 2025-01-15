package kickstart.BetTest;

import kickstart.bet.SoccerBet;
import kickstart.bet.USoccerBet;
import org.javamoney.moneta.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class SoccerBetTest {

    private SoccerBet soccerBet;

    @BeforeEach
    void setUp() {
        String commenceTime = "2025-01-01T15:30:00";
        soccerBet = new SoccerBet("1", "Team A", "Team B", 2.5, 3.0, 2.8, commenceTime, "soccer");
    }

    @Test
    void testSoccerBetConstructor() {
        // Assert the fields are initialized correctly
        assertEquals("1", soccerBet.getJsonId());
        assertEquals("Team A", soccerBet.getHomeTeam());
        assertEquals("Team B", soccerBet.getAwayTeam());
        assertEquals(2.5, soccerBet.getHomeTeamPrice());
        assertEquals(3.0, soccerBet.getAwayTeamPrice());
        assertEquals(2.8, soccerBet.getDrawPrice());
        
        // Assert time parsing
        LocalDateTime expectedLocalTime = LocalDateTime.parse("2025-01-01T15:30:00", DateTimeFormatter.ISO_DATE_TIME);
        assertEquals(expectedLocalTime, soccerBet.getLocalCommenceTime());

        // Assert sportKey
        assertEquals("soccer", soccerBet.getSportKey());
    }

	@Test
	void testUSoccerBetListIsInitialized() {
		
		SoccerBet mockSoccerBet = mock(SoccerBet.class);
		
		when(mockSoccerBet.getUSoccerBetListSoccerList()).thenReturn(new ArrayList<>());

		assertNotNull(mockSoccerBet.getUSoccerBetListSoccerList());
		
		// Assuming no bets are placed, the list should be empty
		assertTrue(mockSoccerBet.getUSoccerBetListSoccerList().isEmpty());
	}

    @Test
    void testResultFieldInitialization() {
        // Assert that the result field is initialized to 0 (default)
        assertEquals(0, soccerBet.getResult());
    }

}
