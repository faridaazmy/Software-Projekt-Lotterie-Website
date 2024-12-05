package kickstart.Managment.Worker;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;

import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.ui.Model;
import lombok.AllArgsConstructor;


import org.salespointframework.core.SalespointRepository;
import org.salespointframework.useraccount.Password;
import org.salespointframework.useraccount.Role;

import org.springframework.stereotype.Service;


import kickstart.user.service.UserService;
import kickstart.user.data.UserForm;
import kickstart.user.data.Customer;
import kickstart.user.repository.CustomerRepository;

import kickstart.bank.CompanyAccountService;
import kickstart.bank.TransferService;

/**
 * Controller zur Handhabung der Arbeitsfunktionen für Mitarbeiter.
 * Verwaltet die Interaktionen mit Kundeninformationen, wie das Suchen und Verwalten von Guthaben.
 * 
 * @author DENIS
 * @version 0.2
 */
@Controller
@AllArgsConstructor
@SessionAttributes("customer")
@RequestMapping("/worker")
public class WorkerController {

    private final UserService userService;
    @Autowired
    private final UserAccountManagement userAccountManagement;
    private final CompanyAccountService companyAccountService;
    private final CustomerRepository customerRepository;
    private final TransferService transferService;



    /**
     * Initialisiert ein neues {@code CustomerInfo}-Objekt und legt es in der Session ab.
     * 
     * @return ein neues {@code CustomerInfo}-Objekt
     */
    @ModelAttribute("customerInfo")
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

        CustomerInfo customerInfo = new CustomerInfo();
        if (!username.isEmpty()) {
            UserAccount user = null;
            Customer customer = null;
            Optional<UserAccount> optionalUser = userAccountManagement.findByUsername(username);
            if (optionalUser.isPresent()) {
                user = optionalUser.get();
                customer = customerRepository.findByUserAccount(user);
            }
            if(user != null) {
                customerInfo.setUsername(username);
                customerInfo.setEmail(user.getEmail());
		        double balance = companyAccountService.balanceOfSender(customer);
                customerInfo.setBalance(balance);

            } else {
                customerInfo.setUsername("USER WITH USERNAME: " + username);
                customerInfo.setEmail("NOT FOUNDED");
                customerInfo.setBalance(80085);
            }
        }

        model.addAttribute("customerInfo", customerInfo);
        model.addAttribute("title", "Mitarbeiter Menü");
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
        
        if (!username.isEmpty()) {
            UserAccount user = null;
            Customer customer = null;
            Optional<UserAccount> optionalUser = userAccountManagement.findByUsername(username);
            if (optionalUser.isPresent()) {
                user = optionalUser.get();
                customer = customerRepository.findByUserAccount(user);
                transferService.processDeposit(value, customer, model);

            }
        }


        
        model.addAttribute("message", "Added " + value + " to your balance");
        model.addAttribute("customer", username);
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
        
        if (!username.isEmpty()) {
            UserAccount user = null;
            Customer customer = null;
            Optional<UserAccount> optionalUser = userAccountManagement.findByUsername(username);
            if (optionalUser.isPresent()) {
                user = optionalUser.get();
                customer = customerRepository.findByUserAccount(user);
                transferService.processWithdrawal(value, customer, model);

            }
        }

        model.addAttribute("message", "Deducted " + value + " from your balance");
        model.addAttribute("customer", username);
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
