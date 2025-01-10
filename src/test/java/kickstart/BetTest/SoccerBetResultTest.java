package kickstart.BetTest;

import kickstart.bet.SoccerBetResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SoccerBetResultTest {

    private SoccerBetResult soccerBetResult;

    @BeforeEach
    void setUp() {
        soccerBetResult = new SoccerBetResult("1", "Team A", "Team B", 2, 1);
    }

    @Test
    void testSoccerBetResultConstructor() {
        // Assert that the fields are correctly initialized via constructor
        assertEquals("1", soccerBetResult.getJsonId());
        assertEquals("Team A", soccerBetResult.getTeam1());
        assertEquals("Team B", soccerBetResult.getTeam2());
        assertEquals(2, soccerBetResult.getTeam1Score());
        assertEquals(1, soccerBetResult.getTeam2Score());
    }

    @Test
    void testSettersAndGetters() {
        // Test setters and getters
        soccerBetResult.setJsonId("2");
        soccerBetResult.setTeam1("Team C");
        soccerBetResult.setTeam2("Team D");
        soccerBetResult.setTeam1Score(3);
        soccerBetResult.setTeam2Score(2);

        // Assert the updated values
        assertEquals("2", soccerBetResult.getJsonId());
        assertEquals("Team C", soccerBetResult.getTeam1());
        assertEquals("Team D", soccerBetResult.getTeam2());
        assertEquals(3, soccerBetResult.getTeam1Score());
        assertEquals(2, soccerBetResult.getTeam2Score());
    }

    @Test
    void testDefaultConstructor() {
        SoccerBetResult defaultSoccerBetResult = new SoccerBetResult();

        // Assert that the fields are not null or have default values
        assertNull(defaultSoccerBetResult.getJsonId());
        assertNull(defaultSoccerBetResult.getTeam1());
        assertNull(defaultSoccerBetResult.getTeam2());
        assertEquals(0, defaultSoccerBetResult.getTeam1Score());
        assertEquals(0, defaultSoccerBetResult.getTeam2Score());
    }
}
