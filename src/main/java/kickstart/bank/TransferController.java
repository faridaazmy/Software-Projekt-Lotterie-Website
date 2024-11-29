package kickstart.bank;

import kickstart.user.data.Consumer;
import kickstart.user.data.Customer;
import kickstart.user.repository.CustomerRepository;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Controller
public class TransferController {
    private Customer customer;
    private final UserAccountManagement userAccountManagement;
    private final CustomerRepository customerRepository;
    private final CompanyAccountService companyAccountService;
    private Consumer consumer;
    //private final UserService userService;

    public TransferController(UserAccountManagement userAccountManagement,
                              CustomerRepository customerRepository,
                              CompanyAccountService companyAccountService) {
        this.userAccountManagement = userAccountManagement;
        this.customerRepository = customerRepository;
        this.companyAccountService = companyAccountService;
    }


//

    @PostMapping(path = "/customerTransferWithdrawal")
    public String makeWithdrawal(@RequestParam double amount, Model model) {
        if (amount <= 0) {
            model.addAttribute("error", "Amount can't be negative");
            showTransferPage(model);
            return "customerTransfer";
        }

        // a. Validation: check if required amount is greater than consumer balance (return error)
        if (amount > customer.getBalance()) {
            model.addAttribute("error", "Amount can't be greater than balance");
            showTransferPage(model);
            return "customerTransfer";
        }

        // b. Call consumer.withdraw(amount): i. Reduce consumer balance
        customer.withdraw(amount);

        // ii.	Add in accountancy transaction with amount
        Transfer withdrawal = new Transfer(consumer, "Withdrawal", LocalDateTime.now(), -amount);
        //c. Call companyAccount.save(Transfer):
        //i. Pass transfer class with amount, current date and details
        companyAccountService.save(withdrawal);

        return "redirect:/customerTransfer";
    }

    @GetMapping(path = "/customerTransfer")
    public String showTransferPage(Model model) {
        String customer_username = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
        String User_FullName = SecurityContextHolder.getContext().getAuthentication().getName();
        model.addAttribute("userName", User_FullName);
        Optional<UserAccount> userAccountOpt = userAccountManagement.findByUsername(customer_username);

        if (userAccountOpt.isPresent()) {
            consumer = userAccountOpt.get();
            // Use the useraccount
            String userEmail = consumer.getEmail();
            model.addAttribute("userEmail", userEmail);

            //Customer customer = customerRepository.findByUserAccount(userAccount);
            // Above is commented unitl it works from other class and below block is for simuation until it work other class
            if (customer == null) {
                customer = new Customer(consumer);
                double amount = 4150.0;
                customer.deposit(amount);
                Transfer InitDeposit = new Transfer(consumer, "Deposit", LocalDateTime.now(), amount);
                companyAccountService.save(InitDeposit);
            }

            if (customer == null) {
                model.addAttribute("error", "Customer not found");
            }

            NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.GERMANY);
            String formattedBalance = currencyFormatter.format(companyAccountService.balanceOfSender(consumer));
            model.addAttribute("balance", formattedBalance);

        } else {
            model.addAttribute("error", "Username not found");
        }
        showTransferHistory(model);


        return "customerTransfer";
    }


    public String showTransferHistory(Model model) {
        // c. Transfer Table Display:
        //i.	Get List of Transfer from CompanyAccount.GetTransferHistoryByConsumer() which returns a Transfer[] Array
        List<Transfer> transfers = companyAccountService.findBySender(consumer);

        //ii.	Sort Transfer[] Date Desc
        transfers.sort((t1, t2) -> t2.getDate().compareTo(t1.getDate()));

        //iii. Iterate on the Transfer[] and use it to build the table: implemented in html
        model.addAttribute("transferArray", transfers);
        return "transfer-history";
    }

}
