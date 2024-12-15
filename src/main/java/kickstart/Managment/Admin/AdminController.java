package kickstart.Managment.Admin;

import org.salespointframework.useraccount.UserAccount;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import kickstart.Managment.Worker.CustomerInfo;
import kickstart.user.service.CustomerService;
import kickstart.user.service.UserService;
import lombok.AllArgsConstructor;
import kickstart.user.data.Role;
import kickstart.user.data.UserForm;
import kickstart.bank.TransferService;

import org.springframework.ui.Model;

/**
 * Der Controller für das Admin-Panel, das die Verwaltung von Lotto- und Fußballstatistiken ermöglicht.
 * Diese Klasse verwaltet die Anzeige von Statistiken und das Eingeben von Gewinnzahlen.
 * <p>
 * Version 0.3: Verbesserung der Funktionen zur Verwaltung von Nutzern und Transferhistorie.
 * </p>
 * 
 * @author DENIS
 * @version 0.3
 */
@Controller
@AllArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@SessionAttributes({"lottoStats", "soccerStats"})
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final CustomerService customerService;
    private final TransferService transferService;


    /**
     * Initialisiert ein {@code LottoStats}-Objekt, das die Lotto-Statistiken speichert.
     * 
     * @return ein neues {@code LottoStats}-Objekt
     */
    @ModelAttribute("lottoStats")
    LottoStats initializeLottoStats() {
        return new LottoStats();
    }

    /**
     * Initialisiert ein {@code SoccerStats}-Objekt für Fußball-Statistiken.
     * 
     * @return ein neues {@code SoccerStats}-Objekt für Fußball
     */
    @ModelAttribute("soccerStats")
    SoccerStats initializeSoccerStats() {
        return new SoccerStats();
    }

    /**
     * Zeigt das Admin-Panel an, das Lotto- und Fußball-Statistiken enthält.
     * Hier können Funktionen zum Abrufen von Lotto- und Fußball-Statistiken eingebaut werden.
     * 
     * @param model das Model-Objekt, das an die View übergeben wird
     * @return der Name der View "admin_panel"
     */
    @GetMapping("")
    public String getAdminPanel(Model model) {
        // Platz für eine Funktion zum Abrufen von Lotto- und Fußball-Infos
        
        LottoStats lottoStats = new LottoStats(1, 1, 1, 1);
        SoccerStats soccerStats = new SoccerStats(1, 1, 1, 1);

        model.addAttribute("lottoStats", lottoStats);
        model.addAttribute("soccerStats", soccerStats);

        model.addAttribute("title", "Admin Panel");
        return "admin_panel"; 
    }

    /**
     * Verarbeitet das Posten der Gewinnzahlen für Lotto und Fußball.
     * Diese Funktion speichert die Gewinnzahlen und leitet den Benutzer zurück zum Admin-Panel.
     * 
     * @param number1 die erste Gewinnzahl
     * @param number2 die zweite Gewinnzahl
     * @param number3 die dritte Gewinnzahl
     * @param number4 die vierte Gewinnzahl
     * @param number5 die fünfte Gewinnzahl
     * @param number6 die sechste Gewinnzahl
     * @param model das Model-Objekt
     * @return eine Umleitung zum Admin-Panel
     */
    @PostMapping("/input_values")
    public String inputWinningValues(
        @RequestParam("number1") int number1,
        @RequestParam("number2") int number2,
        @RequestParam("number3") int number3,
        @RequestParam("number4") int number4,
        @RequestParam("number5") int number5,
        @RequestParam("number6") int number6,
        Model model) {
            
            // Platz für eine Funktion zum Speichern der Gewinnzahlen in der Datenbank
            
            
            return "redirect:/admin";
    }

    /**
     * Zeigt das Formular zur Erstellung eines neuen Admins an.
     * 
     * @param model das Model-Objekt
     * @return der Name der View "admin_create"
     */
    @PostMapping("/create/employer")
    public String getAdminCreationPanel(
        Model model
    ) {
        model.addAttribute("title", "Create new Admin");
        return "admin_create";
    }

    /**
     * Zeigt das Formular zur Erstellung eines neuen Mitarbeiters an.
     * 
     * @param model das Model-Objekt
     * @return der Name der View "worker_create"
     */
    @PostMapping("/create/worker")
    public String getWorkerCreationPanel(
        Model model
    ) {
        model.addAttribute("title", "Create new Mittarbeiter");

        return "worker_create";
    }

    /**
     * Erstellt einen neuen Admin und leitet den Benutzer zurück zum Admin-Panel.
     * 
     * @param model das Model-Objekt
     * @param username der Benutzername des neuen Admins
     * @param password das Passwort des neuen Admins
     * @param email die E-Mail-Adresse des neuen Admins
     * @return eine Umleitung zum Admin-Panel
     */
    @PostMapping("/create/employer/submit")
    public String createNewAdmin(
        Model model,
        @RequestParam("username") String username,
        @RequestParam("password") String password,
        @RequestParam("email") String email
    ){
        UserForm userForm = new UserForm(username, password, email, Role.ADMIN);
		UserAccount userAccount = userService.createUser(userForm);
        customerService.createCustomer(userAccount);

        return "redirect:/admin";
    }

    /**
     * Erstellt einen neuen Mitarbeiter und leitet den Benutzer zurück zum Admin-Panel.
     * 
     * @param model das Model-Objekt
     * @param username der Benutzername des neuen Mitarbeiters
     * @param password das Passwort des neuen Mitarbeiters
     * @param email die E-Mail-Adresse des neuen Mitarbeiters
     * @return eine Umleitung zum Admin-Panel
     */
    @PostMapping("/create/worker/submit")
    public String createNewWorker(
        Model model,
        @RequestParam("username") String username,
        @RequestParam("password") String password,
        @RequestParam("email") String email
    ){
        UserForm userForm = new UserForm(username, password, email, Role.EMPLOYEE);
		UserAccount userAccount = userService.createUser(userForm);
        customerService.createCustomer(userAccount);

        return "redirect:/admin";
    }

    /**
     * Zeigt die Transferhistorie eines bestimmten Benutzers an.
     * 
     * @param model das Model-Objekt
     * @param username der Benutzername des Benutzers, dessen Transaktionen angezeigt werden sollen
     * @return der Name der View "admin_transfers"
     */
    @GetMapping("/transfers")
    public String getTransferHistory(
        Model model,
        @RequestParam("username") String username
    ){
        model.addAttribute("title", "Transfer history");

        transferService.transferHistoryTable(model, username);
        return "admin_transfers";
    }

}
