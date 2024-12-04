package kickstart.Managment.Worker;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.ui.Model;

/**
 * Controller zur Handhabung der Arbeitsfunktionen für Mitarbeiter.
 * Verwaltet die Interaktionen mit Kundeninformationen, wie das Suchen und Verwalten von Guthaben.
 * 
 * @author DENIS
 * @version 0.2
 */
@Controller
@SessionAttributes("customer")
@RequestMapping("/worker")
public class WorkerController {

    /**
     * Initialisiert ein neues {@code CustomerInfo}-Objekt und legt es in der Session ab.
     * 
     * @return ein neues {@code CustomerInfo}-Objekt
     */
    @ModelAttribute("customer")
    CustomerInfo initializeCustomer() {
        return new CustomerInfo();
    }

    /**
     * Zeigt das Hauptmenü für Mitarbeiter an.
     * Wenn ein Benutzername angegeben ist, werden entsprechende Kundendaten geladen.
     * 
     * @param username der Benutzername des Kunden (optional)
     * @param model das Model-Objekt für die Übergabe von Daten an die View
     * @return der Name der View "worker_menu"
     */
    @GetMapping("")
    public String getWorkerMenu(@RequestParam(value = "username", defaultValue = "") String username, Model model) {
        model.addAttribute("title", "Mitarbeiter Menü");

        CustomerInfo customer = new CustomerInfo();

        if (!username.isEmpty()) {
            // Platzhalter für Funktion zum Abrufen von Kundendaten
            customer.setBalance(1231.213);
            customer.setEmail("default@mail.de");
            customer.setUsername(username);
        }

        model.addAttribute("customer", customer);

        return "worker_menu";
    }

    /**
     * Sucht einen Kunden anhand des angegebenen Benutzernamens.
     * 
     * @param username der Benutzername des Kunden
     * @param model das Model-Objekt
     * @return eine Umleitung zur Hauptseite des Mitarbeiters mit dem Benutzernamen als Parameter
     */
    @PostMapping("/findCustomer")
    public String findCustomer(@RequestParam("username") String username, Model model) {
        return "redirect:/worker?username=" + username;
    }

    /**
     * Fügt dem Guthaben des Kunden einen angegebenen Betrag hinzu.
     * 
     * @param value der hinzuzufügende Betrag
     * @param username der Benutzername des Kunden
     * @param model das Model-Objekt
     * @return eine Umleitung zur Hauptseite des Mitarbeiters mit aktualisiertem Guthaben
     */
    @PostMapping("/uploadMoney")
    public String uploadMoney(@RequestParam("value") double value, @RequestParam(value = "username") String username, Model model) {
        model.addAttribute("message", "Added " + value + " to your balance");
        model.addAttribute("customer", username);

        // Platzhalter für Funktion zum Hinzufügen von Geld

        return "redirect:/worker?username=" + username; 
    }

    /**
     * Zieht einen angegebenen Betrag vom Guthaben des Kunden ab.
     * 
     * @param value der abzuziehende Betrag
     * @param username der Benutzername des Kunden
     * @param model das Model-Objekt
     * @return eine Umleitung zur Hauptseite des Mitarbeiters mit aktualisiertem Guthaben
     */
    @PostMapping("/removeMoney")
    public String removeMoney(@RequestParam("value") double value, @RequestParam(value = "username") String username, Model model) {
        model.addAttribute("message", "Deducted " + value + " from your balance");
        model.addAttribute("customer", username);

        // Platzhalter für Funktion zum Abziehen von Geld

        return "redirect:/worker?username=" + username; 
    }

    /**
     * Lädt den Kontostand des Kunden neu.
     * 
     * @param username der Benutzername des Kunden
     * @return eine Umleitung zur Hauptseite des Mitarbeiters
     */
    @PostMapping("/reloadBalance")
    public String reloadMoney(@RequestParam(value = "username") String username) {
        return "redirect:/worker?username=" + username; 
    }
}
