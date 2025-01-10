package kickstart.Managment.Admin;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

public class SoccerStatsTest {

    @Test
    void testDefaultConstructor() {
        SoccerStats stats = new SoccerStats();

        assertEquals(0, stats.getMemberCount());
        assertEquals(null, stats.getContributionCount());
        assertEquals(0, stats.getWinningTicketCount());
        assertEquals(null, stats.getWinnings());
    }

    @Test
    void testParameterizedConstructor() {
        SoccerStats stats = new SoccerStats(50, "100", 20, "500.5");

        assertEquals(50, stats.getMemberCount());
        assertEquals("100", stats.getContributionCount());
        assertEquals(20, stats.getWinningTicketCount());
        assertEquals("500.5", stats.getWinnings());
    }

    @Test
    void testSettersAndGetters() {
        SoccerStats stats = new SoccerStats();
        stats.setMemberCount(60);
        stats.setContributionCount("120");
        stats.setWinningTicketCount(30);
        stats.setWinnings("1000.75");

        assertEquals(60, stats.getMemberCount());
        assertEquals("120", stats.getContributionCount());
        assertEquals(30, stats.getWinningTicketCount());
        assertEquals("1000.75", stats.getWinnings());
    }

    @Test
    void testGetStats() {
        SoccerStats stats = new SoccerStats(40, "80", 10, "300.0");
        List<String> statsList = stats.getStats();

        assertEquals(4, statsList.size());
        assertEquals("40", statsList.get(0));
        assertEquals("80", statsList.get(1));
        assertEquals("10", statsList.get(2));
        assertEquals("300.0", statsList.get(3));
    }
}
