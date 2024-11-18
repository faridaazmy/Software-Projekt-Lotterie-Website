package kickstart.controller;

import bet.Bet;
import bet.BetRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/soccer") // Base URL for all mappings in this controller
public class SoccerCatalogController{
	private static final String SOCCER_CATALOG_VIEW = "soccerCatalog";
	private static final String ATTRIBUTE_TIME = "time";
	private static final String ATTRIBUTE_TITLE = "title";

	@GetMapping("/")
	public String soccerCatalog(@RequestParam(value = "selectedDate", defaultValue = "today") String selectedDate, Model model) throws IOException {
		BetRepository betrepo = new BetRepository();
		betrepo.updateBet();
		List<Bet> bets = betrepo.getBets();
		model.addAttribute("bets", bets);
		model.addAttribute("title", "Fußball");
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		model.addAttribute("selectedDate", selectedDate);
		return SOCCER_CATALOG_VIEW;
	}


	@GetMapping("/bundesliga")
	public String bundesligaCatalog(@RequestParam(value = "selectedDate", defaultValue = "today") String selectedDate, Model model) throws IOException {
		BetRepository betrepo = new BetRepository();
		betrepo.updateBet();
		List<Bet> bets = betrepo.filterBetsByString("soccer_germany_bundesliga");
		model.addAttribute("bets", bets);
		model.addAttribute("title", "Bundesliga");
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		model.addAttribute("selectedDate", selectedDate);

		return SOCCER_CATALOG_VIEW;
	}

	@PostMapping("/submit")
	public String handleInput(@RequestParam("inputAmount") int inputAmount,
							  @RequestParam("homeTeamPrice") int homeTeamPrice,
							  @RequestParam("drawPrice") int drawPrice,
							  @RequestParam("awayTeamPrice") int awayTeamPrice,
							  @RequestParam("aktion") int aktion,
							  Model model) {

		double possibleWinning = 0;

		switch (aktion) {
			case 1:
				possibleWinning = inputAmount * homeTeamPrice;
				break;
			case 2:
				possibleWinning = inputAmount * drawPrice;
				break;
			case 3:
				possibleWinning = inputAmount * awayTeamPrice;
				break;
		}

		model.addAttribute("possibleWinning", possibleWinning);
		return "soccerCatalog";
	}

	@GetMapping("/bundesliga_2")
	public String bundesliga2Catalog(@RequestParam(value = "selectedDate", defaultValue = "today") String selectedDate, Model model) throws IOException {
		BetRepository betrepo = new BetRepository();
		betrepo.updateBet();
		List<Bet> bets = betrepo.filterBetsByString("soccer_germany_bundesliga2");
		model.addAttribute("title", "2. Bundesliga");
		model.addAttribute("bets", bets);
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		model.addAttribute("selectedDate", selectedDate);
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


	public String calculate(
		@RequestParam("inputAmount") String amount,
		Model model) {
		try {
			double num1 = Double.parseDouble(amount);

			model.addAttribute("result", amount);
		} catch (NumberFormatException e) {
			model.addAttribute("result", "Ungültige Eingabe. Bitte Zahlen eingeben.");
		}

		return "calculator";
	}

}
