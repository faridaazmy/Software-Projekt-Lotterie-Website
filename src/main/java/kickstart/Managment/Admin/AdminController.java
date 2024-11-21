package kickstart.Managment.Admin;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import kickstart.Managment.Worker.CustomerInfo;

import org.springframework.ui.Model;


@Controller
@SessionAttributes({"lottoStats", "soccerStats"})
@RequestMapping("/admin")
public class AdminController {

    @ModelAttribute("lottoStats")
    LottoStats initializeLottoStats() {
        return new LottoStats();
    }

    @ModelAttribute("soccerStats")
    LottoStats initializeSoccerStats() {
        return new LottoStats();
    }

    @GetMapping("")
    public String getAdminPanel(Model model) {
        //Place for function to get info about Lotto and Soccer
        
        LottoStats lottoStats = new LottoStats(1,1,1,1);
        SoccerStats soccerStats = new SoccerStats(1, 1, 1, 1);

        model.addAttribute("lottoStats", lottoStats);
        model.addAttribute("soccerStats", soccerStats);

        model.addAttribute("title", "Admin Panel");
        return "admin_panel"; 
    }

    @PostMapping("/input_values")
    public String inputWinningValues(
        @RequestParam("number1") int number1,
        @RequestParam("number2") int number2,
        @RequestParam("number3") int number3,
        @RequestParam("number4") int number4,
        @RequestParam("number5") int number5,
        @RequestParam("number6") int number6,
        Model model) {
            
            //place for function for pushing winning number to database
            
            model.addAttribute("title", "Admin Panel");
            return "redirect:/admin";

    }
}

