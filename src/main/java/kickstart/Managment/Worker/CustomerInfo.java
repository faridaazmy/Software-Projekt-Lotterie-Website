package kickstart.Managment.Worker;

/**
 * Eine Klasse zur Speicherung von Informationen über einen Kunden, 
 * der von einem Mitarbeiter gesucht wird, zur Anzeige auf der Webseite.
 * 
 * Diese Klasse enthält den Benutzernamen, die E-Mail-Adresse und das 
 * Guthaben des Kunden.
 * 
 * @author DENIS
 * @version 1.0
 */
public class CustomerInfo {

    /** Der Benutzername des Kunden. */
    private String username; 
    
    /** Die E-Mail-Adresse des Kunden. */
    private String email; 
    
    /** Das Guthaben des Kunden. */
    private String balance;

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
    public CustomerInfo(String username, String email, String balance) {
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
    public String getBalance() {
        return balance;
    }

    /**
     * Setzt das Guthaben des Kunden.
     *
     * @param balance das neue Guthaben des Kunden
     */
    public void setBalance(String balance) {
        this.balance = balance;
    }
}
