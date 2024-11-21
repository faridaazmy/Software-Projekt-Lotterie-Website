package kickstart.Managment.Admin;

import java.util.ArrayList;
import java.util.List;

public class SoccerStats {
    private int memberCount;
    private int contributionCount;
    private int winningTicketCount;
    private double winnings;

    public SoccerStats() {
        
    }
    
    public SoccerStats(int memberCount, int contributionCount, int winningTicketCount, double winnings) {
        this.memberCount = memberCount;
        this.contributionCount = contributionCount;
        this.winningTicketCount = winningTicketCount;
        this.winnings = winnings;
    }

    public int getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(int memberCount) {
        this.memberCount = memberCount;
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
        
        stats.add("" + memberCount);
        stats.add("" + contributionCount);
        stats.add("" + winningTicketCount);
        stats.add("" + winnings);

        return stats;
    }
}
