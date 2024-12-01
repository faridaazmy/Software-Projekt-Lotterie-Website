package kickstart.Managment.Worker;

/**
 * Eine Klasse zur Speicherung von Informationen über einen Kunden, 
 * den ein Mitarbeiter sucht, zur Anzeige auf der Webseite.
 * 
 * @author DENIS
 * @version 0.2
 */
public class CustomerInfo {

    /** Der Benutzername des Kunden. */
    private String username; 
    
    /** Die E-Mail-Adresse des Kunden. */
    private String email; 
    
    /** Das Guthaben des Kunden. */
    private double balance;

    /**
     * Standardkonstruktor. Erstellt eine leere Instanz der Klasse {@code CustomerInfo}.
     */
    public CustomerInfo() {}

    /**
     * Konstruktor mit Parametern. 
     * Erstellt eine Instanz der Klasse {@code CustomerInfo} mit den angegebenen Werten.
     *
     * @param username der Benutzername des Kunden
     * @param email die E-Mail-Adresse des Kunden
     * @param balance das Guthaben des Kunden
     */
    public CustomerInfo(String username, String email, double balance) {
        this.username = username;
        this.email = email;
        this.balance = balance;
    }

    /**
     * Gibt den Benutzernamen des Kunden zurück.
     *
     * @return der Benutzername des Kunden
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Setzt den Benutzernamen des Kunden.
     *
     * @param username der neue Benutzername des Kunden
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Gibt die E-Mail-Adresse des Kunden zurück.
     *
     * @return die E-Mail-Adresse des Kunden
     */
    public String getEmail() {
        return email;
    }

    /**
     * Setzt die E-Mail-Adresse des Kunden.
     *
     * @param email die neue E-Mail-Adresse des Kunden
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gibt das Guthaben des Kunden zurück.
     *
     * @return das Guthaben des Kunden
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Setzt das Guthaben des Kunden.
     *
     * @param balance das neue Guthaben des Kunden
     */
    public void setBalance(double balance) {
        this.balance = balance;
    }
}
