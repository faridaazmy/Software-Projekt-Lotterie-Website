package kickstart.Managment.Worker;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.ui.Model;

@Controller
@SessionAttributes("customer")
public class WorkerController {

    @ModelAttribute("customer")
    CustomerInfo initializeCustomer() {
        return new CustomerInfo();
    }

    @GetMapping("/worker")
    public String getWorkerMenu(Model model) {
        model.addAttribute("title", "Worker Menu");
        return "worker_menu";
    }

    @PostMapping("/findCustomer")
    public String findCustomer(@RequestParam("username") String username, Model model) {

        CustomerInfo customer = new CustomerInfo();
        customer.setUsername(username);

        model.addAttribute("customer", customer);

        return "redirect:/worker";
    }
            
    @PostMapping("/uploadMoney")
    public String uploadMoney(@RequestParam("value") double value, Model model) {
    
        model.addAttribute("message", "Added " + value + " to your balance");

        return "redirect:/worker"; 
    }

    @PostMapping("/removeMoney")
    public String removeMoney(@RequestParam("value") double value, Model model) {
  
        model.addAttribute("message", "Deducted " + value + " from your balance");

        
        return "redirect:/worker"; 
    }

    @PostMapping("/reloadBalance")
    public String reloadMoney() {
        
        return "redirect:/worker"; 
    }
}
