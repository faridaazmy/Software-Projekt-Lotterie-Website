package kickstart.bet;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/sport")
public class SoccerCatalogController {


    @GetMapping("")
    public String SoccerCatalog(Model model) {


    return "SoccerCatalog";
    }

}