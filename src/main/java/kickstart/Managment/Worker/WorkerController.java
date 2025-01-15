package kickstart.Managment.Worker;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Optional;

import kickstart.bank.service.CompanyAccountService;
import kickstart.bank.service.TransferService;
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
import org.springframework.ui.Model;
import lombok.AllArgsConstructor;

import kickstart.user.data.Customer;
import kickstart.user.repository.CustomerRepository;

/**
 * Controller zur Verwaltung der Mitarbeiterfunktionen.
 * 
 * Dieser Controller bietet Funktionen für die Interaktion mit Kundeninformationen, 
 * wie das Suchen von Kunden, das Hinzufügen oder Abziehen von Guthaben und das Anzeigen 
 * des Mitarbeiter-Menüs.
 * 
 * @author DENIS
 * @version 1.0
 */
@Controller
@AllArgsConstructor
@SessionAttributes("customer")
@PreAuthorize("hasRole('EMPLOYEE') or hasRole('ADMIN')")
@RequestMapping("/worker")
public class WorkerController {

    @Autowired
    private final UserAccountManagement userAccountManagement;
    private final CompanyAccountService companyAccountService;
    private final CustomerRepository customerRepository;
    private final TransferService transferService;

    private final NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.GERMANY);

    /**
     * Initialisiert ein neues {@code CustomerInfo}-Objekt und speichert es in der Session.
     * 
     * @return ein neues {@code CustomerInfo}-Objekt
     */
    @ModelAttribute("customerInfo")
    CustomerInfo initializeCustomer() {
        return new CustomerInfo();
    }

    /**
     * Zeigt das Hauptmenü für Mitarbeiter an.
     * Wenn ein Benutzername angegeben wird, werden die entsprechenden Kundendaten geladen.
     * 
     * @param username der Benutzername des Kunden (optional)
     * @param model das Model-Objekt für die Datenübergabe an die View
     * @return der Name der View "worker_menu"
     */
    @GetMapping("")
    public String getWorkerMenu(@RequestParam(value = "username", defaultValue = "") String username, Model model) {

        CustomerInfo customerInfo = new CustomerInfo();
        if (!username.isEmpty()) {
            UserAccount user = null;
            Customer customer = null;
            Optional<UserAccount> optionalUser = userAccountManagement.findByUsername(username);
            if (optionalUser.isPresent()) {
                user = optionalUser.get();
                customer = customerRepository.findByUserAccount(user);
            }
            if (user != null) {
                customerInfo.setUsername(username);
                customerInfo.setEmail(user.getEmail());
                double balance = companyAccountService.balanceOfSender(customer);
                String formattedBalance = currencyFormatter.format(balance);
                customerInfo.setBalance(formattedBalance);
            } else {
                customerInfo.setUsername("");
            }
        }

        model.addAttribute("customerInfo", customerInfo);
        model.addAttribute("title", "Mitarbeiter-Menü");
        return "worker_menu";
    }

    /**
     * Sucht einen Kunden basierend auf dem angegebenen Benutzernamen.
     * 
     * @param username der Benutzername des Kunden
     * @param model das Model-Objekt
     * @return eine Umleitung zur Mitarbeiter-Hauptseite mit dem Benutzernamen als Parameter
     */
    @PostMapping("/findCustomer")
    public String findCustomer(@RequestParam("username") String username, Model model) {
        return "redirect:/worker?username=" + username;
    }

    /**
     * Fügt dem Guthaben eines Kunden einen angegebenen Betrag hinzu.
     * 
     * @param value der hinzuzufügende Betrag
     * @param username der Benutzername des Kunden
     * @param model das Model-Objekt
     * @return eine Umleitung zur Mitarbeiter-Hauptseite mit aktualisiertem Guthaben
     */
    @PostMapping("/uploadMoney")
    public String uploadMoney(@RequestParam("value") double value, @RequestParam(value = "username") String username, Model model) {
        transferService.processDeposit(value, model, username);

        model.addAttribute("message", "Es wurden " + value + " zum Guthaben hinzugefügt.");
        model.addAttribute("customer", username);
        return "redirect:/worker?username=" + username;
    }

    /**
     * Zieht einen angegebenen Betrag vom Guthaben eines Kunden ab.
     * 
     * @param value der abzuziehende Betrag
     * @param username der Benutzername des Kunden
     * @param model das Model-Objekt
     * @return eine Umleitung zur Mitarbeiter-Hauptseite mit aktualisiertem Guthaben
     */
    @PostMapping("/removeMoney")
    public String removeMoney(@RequestParam("value") double value, @RequestParam(value = "username") String username, Model model) {
        String result = transferService.processWithdrawal(value, username, model);

        if ("error".equals(result)) {
            getWorkerMenu(username, model);
            return "worker_menu";
        }

        model.addAttribute("message", "Es wurden " + value + " vom Guthaben abgezogen.");
        model.addAttribute("customer", username);
        return "redirect:/worker?username=" + username;
    }

    /**
     * Aktualisiert den Kontostand eines Kunden.
     * 
     * @param username der Benutzername des Kunden
     * @return eine Umleitung zur Mitarbeiter-Hauptseite
     */
    @PostMapping("/reloadBalance")
    public String reloadMoney(@RequestParam(value = "username") String username) {
        return "redirect:/worker?username=" + username;
    }
}
