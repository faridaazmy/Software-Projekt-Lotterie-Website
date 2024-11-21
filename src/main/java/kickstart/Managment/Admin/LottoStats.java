package kickstart.Managment.Admin;

import java.util.ArrayList;
import java.util.List;

public class LottoStats {
    private int ticketCount;
    private int contributionCount;
    private int winningTicketCount;
    private double winnings;

    public LottoStats() {
        
    }

    public LottoStats(int ticketCount, int contributionCount, int winningTicketCount, double winnings) {
        this.ticketCount = ticketCount;
        this.contributionCount = contributionCount;
        this.winningTicketCount = winningTicketCount;
        this.winnings = winnings;
    }

    public int getTicketCount() {
        return ticketCount;
    }

    public void setTicketCount(int ticketCount) {
        this.ticketCount = ticketCount;
    }

    public int getContributionCount() {
        return contributionCount;
    }

    public void setContributionCount(int contributionCount) {
        this.contributionCount = contributionCount;
    }

    public int getWinningTicketCount() {
        return winningTicketCount;
    }

    public void setWinningTicketCount(int winningTicketCount) {
        this.winningTicketCount = winningTicketCount;
    }

    public double getWinnings() {
        return winnings;
    }

    public void setWinnings(double winnings) {
        this.winnings = winnings;
    } 

    public List<String> getStats() {
        List<String> stats = new ArrayList<>();
        
        stats.add("" + ticketCount);
        stats.add("" + contributionCount);
        stats.add("" + winningTicketCount);
        stats.add("" + winnings);

        return stats;
    }
}
