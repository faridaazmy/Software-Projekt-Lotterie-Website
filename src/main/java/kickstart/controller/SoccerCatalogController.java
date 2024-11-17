package kickstart.controller;

import bet.Bet;
import bet.BetRepository;
import bet.SoccerBet;
import org.salespointframework.catalog.Catalog;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/soccer") // Base URL for all mappings in this controller
public class SoccerCatalogController {
	private final List<Bet> bets = List.of(
			new SoccerBet("1213", "Bayer Munich", "Borussia Dortmund", 1.5, 2.8, 3.2, "2024-11-20T18:00:00", "soccer_germany_bundesliga"),
			new SoccerBet("2", "Liverpool", "Manchester City", 1.8, 2.6, 3.5, "2024-11-21T20:00:00", "soccer_germany_bundesliga"),
			new SoccerBet("3", "Real Madrid", "Barcelona", 2.0, 2.4, 3.0, "2024-11-22T21:00:00", "soccer_germany_bundesliga2")
	);
	private static final String SOCCER_CATALOG_VIEW = "soccerCatalog";
	private static final String ATTRIBUTE_TIME = "time";
	private static final String ATTRIBUTE_TITLE = "title";

	@GetMapping("/")
	public String soccerCatalog(Model model) {
		model.addAttribute("bets", bets);
		model.addAttribute("title", "soccerBet.home.title");
		return SOCCER_CATALOG_VIEW;
	}

	@GetMapping("/bundesliga")
	public String bundesligaCatalog(Model model) {
		model.addAttribute("bets", bets);
		model.addAttribute("title", "Bundesliga");
		return SOCCER_CATALOG_VIEW;
	}

	@GetMapping("/bundesliga_2")
	public String bundesliga2Catalog(Model model) {
		model.addAttribute("title", "2. Bundesliga");
		model.addAttribute("bets", bets);
		return SOCCER_CATALOG_VIEW;
	}

	/**
	 * Populate the model with common attributes.
	 *
	 * @param model Model object to add attributes to.
	 * @param titleKey The key for the title attribute.
	 */
	private void populateModel(Model model, String titleKey) {
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		model.addAttribute(ATTRIBUTE_TITLE, titleKey);
	}

	@GetMapping("/**")
	public String handleUnknownPath(Model model) {
		populateModel(model, "soccerBet.error.title");
		return "errorPage"; // Assuming you have an error view template
	}
}
