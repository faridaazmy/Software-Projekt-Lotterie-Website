package kickstart.Managment.Admin;

import java.util.ArrayList;
import java.util.List;

/**
 * Klasse zur Speicherung von Informationen über Fußballwetten für die Anzeige
 * im Admin-Panel.
 * Diese Klasse speichert Details wie die Anzahl der Mitglieder, Wettbeträge, 
 * Gewinnscheine und die Gesamtsumme der Gewinne.
 * 
 * @author DENIS
 * @version 1.0
 */
public class SoccerStats {

    /** Die Anzahl der Mitglieder, die an den Wetten teilnehmen. */
    private int memberCount;

    /** Die Gesamtsumme der Beiträge (Wettbeträge) in den Wetten. */
    private String contributionCount;

    /** Die Anzahl der Gewinnscheine in den Wetten. */
    private int winningTicketCount;

    /** Die Gesamtsumme der Gewinne aus den Wetten. */
    private String winnings;

    /**
     * Standardkonstruktor. Erstellt eine leere Instanz der Klasse {@code SoccerStats}.
     */
    public SoccerStats() {
    }

    /**
     * Konstruktor mit Parametern.
     * Erstellt eine Instanz der Klasse {@code SoccerStats} mit den angegebenen Werten.
     * 
     * @param memberCount die Anzahl der Mitglieder
     * @param contributionCount die Gesamtsumme der Beiträge
     * @param winningTicketCount die Anzahl der Gewinnscheine
     * @param winnings die Gesamtsumme der Gewinne
     */
    public SoccerStats(int memberCount, String contributionCount, int winningTicketCount, String winnings) {
        this.memberCount = memberCount;
        this.contributionCount = contributionCount;
        this.winningTicketCount = winningTicketCount;
        this.winnings = winnings;
    }

    /**
     * Gibt die Anzahl der Mitglieder zurück.
     * 
     * @return die Anzahl der Mitglieder
     */
    public int getMemberCount() {
        return memberCount;
    }

    /**
     * Setzt die Anzahl der Mitglieder.
     * 
     * @param memberCount die neue Anzahl der Mitglieder
     */
    public void setMemberCount(int memberCount) {
        this.memberCount = memberCount;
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
     * @param contributionCount die neue Gesamtsumme der Beiträge
     */
    public void setContributionCount(String contributionCount) {
        this.contributionCount = contributionCount;
    }

    /**
     * Gibt die Anzahl der Gewinnscheine zurück.
     * 
     * @return die Anzahl der Gewinnscheine
     */
    public int getWinningTicketCount() {
        return winningTicketCount;
    }

    /**
     * Setzt die Anzahl der Gewinnscheine.
     * 
     * @param winningTicketCount die neue Anzahl der Gewinnscheine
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
     * @param winnings die neue Gesamtsumme der Gewinne
     */
    public void setWinnings(String winnings) {
        this.winnings = winnings;
    }

    /**
     * Gibt eine Liste mit Statistiken als Strings zurück.
     * 
     * @return eine Liste von Strings, die die Statistiken repräsentieren
     */
    public List<String> getStats() {
        List<String> stats = new ArrayList<>();

        stats.add("" + memberCount);
        stats.add("" + contributionCount);
        stats.add("" + winningTicketCount);
        stats.add("" + winnings);

        return stats;
    }
}
