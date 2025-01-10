package kickstart.Managment.Admin;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

public class LottoStatsTest {

    @Test
    void testDefaultConstructor() {
        LottoStats stats = new LottoStats();

        assertEquals(0, stats.getTicketCount());
        assertEquals(null, stats.getContributionCount());
        assertEquals(0, stats.getWinningTicketCount());
        assertEquals(null, stats.getWinnings());
    }

    @Test
    void testParameterizedConstructor() {
        LottoStats stats = new LottoStats(10, "20", 5, "100.5");

        assertEquals(10, stats.getTicketCount());
        assertEquals("20", stats.getContributionCount());
        assertEquals(5, stats.getWinningTicketCount());
        assertEquals("100.5", stats.getWinnings());
    }

    @Test
    void testSettersAndGetters() {
        LottoStats stats = new LottoStats();
        stats.setTicketCount(15);
        stats.setContributionCount("30");
        stats.setWinningTicketCount(10);
        stats.setWinnings("200.75");

        assertEquals(15, stats.getTicketCount());
        assertEquals("30", stats.getContributionCount());
        assertEquals(10, stats.getWinningTicketCount());
        assertEquals("200.75", stats.getWinnings());
    }

    @Test
    void testGetStats() {
        LottoStats stats = new LottoStats(8, "16", 4, "50.0");
        List<String> statsList = stats.getStats();

        assertEquals(4, statsList.size());
        assertEquals("8", statsList.get(0));
        assertEquals("16", statsList.get(1));
        assertEquals("4", statsList.get(2));
        assertEquals("50.0", statsList.get(3));
    }
}
