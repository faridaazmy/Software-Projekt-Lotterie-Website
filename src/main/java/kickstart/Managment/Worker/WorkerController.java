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

@Controller
@SessionAttributes("customer")
@RequestMapping("/worker")
public class WorkerController {

    @ModelAttribute("customer")
    CustomerInfo initializeCustomer() {
        return new CustomerInfo();
    }

    @GetMapping("")
    public String getWorkerMenu(@RequestParam(value = "username", defaultValue = "") String username,Model model) {
        model.addAttribute("title", "Worker Menu");

        CustomerInfo customer = new CustomerInfo();;

        if(!username.isEmpty()) {

            //place for function to request user data with username
            customer.setBalance(1231.213);
            customer.setEmail("default@mail.de");
            customer.setUsername(username);
        };

        model.addAttribute("customer", customer);

        return "worker_menu";
    }

    @PostMapping("/findCustomer")
    public String findCustomer(@RequestParam("username") String username, Model model) {

        return "redirect:/worker?username=" + username;
    }
            
    @PostMapping("/uploadMoney")
    public String uploadMoney(@RequestParam("value") double value,@RequestParam(value = "username") String username, Model model) {
    
        model.addAttribute("message", "Added " + value + " to your balance");
        model.addAttribute("customer", username);

        //space for function to add money to balance

        return "redirect:/worker?username=" + username; 
    }

    @PostMapping("/removeMoney")
    public String removeMoney(@RequestParam("value") double value,@RequestParam(value = "username") String username, Model model) {
  
        model.addAttribute("message", "Deducted " + value + " from your balance");
        model.addAttribute("customer", username);

        //space for function to remove money from balance

        return "redirect:/worker?username=" + username; 
    }

    @PostMapping("/reloadBalance")
    public String reloadMoney(@RequestParam(value = "username") String username) {
        
        return "redirect:/worker?username=" + username; 
    }
}
