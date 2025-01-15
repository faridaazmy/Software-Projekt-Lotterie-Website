package kickstart.Managment.Admin;

import java.util.ArrayList;
import java.util.List;

/**
 * Eine Klasse zur Speicherung von Lotto-Statistiken, die für die Anzeige in der Admin-Oberfläche verwendet wird.
 * Diese Klasse enthält Informationen zu Ticketanzahl, Beitragssummen, Gewinn-Tickets und Gesamtgewinnen.
 * 
 * @author DENIS
 * @version 1.0
 */
public class LottoStats {
    
    /** Die Anzahl der Tickets. */
    private int ticketCount;
    
    /** Die Gesamtsumme der Beiträge. */
    private String contributionCount;
    
    /** Die Anzahl der Gewinn-Tickets. */
    private int winningTicketCount;
    
    /** Die Gesamtsumme der Gewinne. */
    private String winnings;

    /**
     * Standardkonstruktor, der eine leere Instanz der Klasse erstellt.
     */
    public LottoStats() {
        
    }

    /**
     * Konstruktor, der eine Instanz der Klasse mit den angegebenen Werten erstellt.
     * 
     * @param ticketCount die Anzahl der Tickets
     * @param contributionCount die Gesamtsumme der Beiträge
     * @param winningTicketCount die Anzahl der Gewinn-Tickets
     * @param winnings die Gesamtsumme der Gewinne
     */
    public LottoStats(int ticketCount, String contributionCount, int winningTicketCount, String winnings) {
        this.ticketCount = ticketCount;
        this.contributionCount = contributionCount;
        this.winningTicketCount = winningTicketCount;
        this.winnings = winnings;
    }

    /**
     * Gibt die Anzahl der Tickets zurück.
     * 
     * @return die Anzahl der Tickets
     */
    public int getTicketCount() {
        return ticketCount;
    }

    /**
     * Setzt die Anzahl der Tickets.
     * 
     * @param ticketCount die Anzahl der Tickets
     */
    public void setTicketCount(int ticketCount) {
        this.ticketCount = ticketCount;
    }

    /**
     * Gibt die Gesamtsumme der Beiträge zurück.
     * 
     * @return die Gesamtsumme der Beiträge
     */
    public String getContributionCount() {
        return contributionCount;
    }

    /**
     * Setzt die Gesamtsumme der Beiträge.
     * 
     * @param contributionCount die Gesamtsumme der Beiträge
     */
    public void setContributionCount(String contributionCount) {
        this.contributionCount = contributionCount;
    }

    /**
     * Gibt die Anzahl der Gewinn-Tickets zurück.
     * 
     * @return die Anzahl der Gewinn-Tickets
     */
    public int getWinningTicketCount() {
        return winningTicketCount;
    }

    /**
     * Setzt die Anzahl der Gewinn-Tickets.
     * 
     * @param winningTicketCount die Anzahl der Gewinn-Tickets
     */
    public void setWinningTicketCount(int winningTicketCount) {
        this.winningTicketCount = winningTicketCount;
    }

    /**
     * Gibt die Gesamtsumme der Gewinne zurück.
     * 
     * @return die Gesamtsumme der Gewinne
     */
    public String getWinnings() {
        return winnings;
    }

    /**
     * Setzt die Gesamtsumme der Gewinne.
     * 
     * @param winnings die Gesamtsumme der Gewinne
     */
    public void setWinnings(String winnings) {
        this.winnings = winnings;
    }

    /**
     * Gibt die Lotto-Statistiken als Liste von Strings zurück.
     * Diese Methode wird verwendet, um die Statistiken in der Admin-Oberfläche anzuzeigen.
     * 
     * @return eine Liste mit den Lotto-Statistiken (Ticketanzahl, Beitragsanzahl, Gewinn-Tickets, Gesamtgewinne)
     */
    public List<String> getStats() {
        List<String> stats = new ArrayList<>();
        
        stats.add("" + ticketCount);
        stats.add("" + contributionCount);
        stats.add("" + winningTicketCount);
        stats.add("" + winnings);

        return stats;
    }
}
