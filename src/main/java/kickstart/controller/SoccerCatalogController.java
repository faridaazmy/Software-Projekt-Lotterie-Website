package kickstart.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/catalog")
public class SoccerCatalogController {

	@GetMapping("/")
	public String soccerCatalog(Model model) {
		model.addAttribute("time", LocalDateTime.now());
		return "soccerCatalog";
	}
}