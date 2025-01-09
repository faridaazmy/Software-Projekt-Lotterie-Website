package kickstart.Managment.Admin;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Optional;

import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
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
import kickstart.bet.UBetService;
import org.salespointframework.useraccount.UserAccountManagement;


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
    private final UBetService uBetService;
    private final UserAccountManagement userAccountManagement;
    
    private final NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.GERMANY);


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
        
        int lottoTicketsCount = uBetService.countLottoTickets();
        double lottoBetCost = uBetService.getLottoBetsCost();
        String formattedLottoBetCost = currencyFormatter.format(lottoBetCost);
        int countWinningLottoBets = uBetService.countWinningLottoBets();
        double totalLottoBetsWins = uBetService.getTotalLottoBetsWins();
        String formattedTotalLottoBetsWins = currencyFormatter.format(totalLottoBetsWins);


        int soccerTicketsCount = uBetService.countSoccerTickets();
        double soccerBetCost = uBetService.getSoccerBetsCost();
        String formattedsoccerBetCost = currencyFormatter.format(soccerBetCost);
        int soccerWinnersCount = uBetService.countWinningSoccerBets();
        double totalSoccerBetsWins = uBetService.getTotalSoccerBetsWins();
        String formattedtotalSoccerBetsWins= currencyFormatter.format(totalSoccerBetsWins);


        LottoStats lottoStats = new LottoStats(lottoTicketsCount, formattedLottoBetCost, countWinningLottoBets, formattedTotalLottoBetsWins);
        SoccerStats soccerStats = new SoccerStats(soccerTicketsCount, formattedsoccerBetCost, soccerWinnersCount, formattedtotalSoccerBetsWins);

        model.addAttribute("lottoStats", lottoStats);
        model.addAttribute("soccerStats", soccerStats);

        model.addAttribute("title", "Admin Panel");
        return "admin_panel"; 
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

        Optional<UserAccount> optionalUser = userAccountManagement.findByUsername(username);
        if (optionalUser.isPresent()) {
            transferService.transferHistoryTable(model, username);   
        } else {
            model.addAttribute("error", "User not found");
        }
        return "admin_transfers";
    }

}
