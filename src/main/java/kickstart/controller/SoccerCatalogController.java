package kickstart.controller;

import kickstart.bet.Bet;
import kickstart.bet.BetRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
@AllArgsConstructor
@Controller
@RequestMapping("/soccer/") // Base URL for all mappings in this controller
public class SoccerCatalogController{
	private static final String SOCCER_CATALOG_VIEW = "soccerCatalog";
	private static final String ATTRIBUTE_TIME = "time";
	private static final String ATTRIBUTE_TITLE = "title";

	@GetMapping("")
	public String soccerCatalog(@RequestParam(value = "selectedDate", defaultValue = "today") String selectedDate,Model model) throws IOException {
		/*BetRepository betrepo = new BetRepository();
		betrepo.updateBet();
		System.out.println(selectedDate);
		List<Bet> bets;
		if(selectedDate.equals("today")){
			System.out.println("today");
			LocalDate date = LocalDate.now();
			String formattedDate = date.format(DateTimeFormatter.ofPattern("dd.MM"));
			bets = betrepo.filterBetsByString(formattedDate);
		}
		else{
			System.out.println("not today");
			bets = betrepo.filterBetsByString(selectedDate);
		}
		model.addAttribute("bets", bets);
		model.addAttribute("title", "Fußball");
		model.addAttribute("selectedDate", selectedDate);
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());

		 */
		return SOCCER_CATALOG_VIEW;
	}


	@GetMapping("bundesliga/")
	public String bundesligaCatalog(@RequestParam(value = "selectedDate", defaultValue = "today") String selectedDate,Model model) throws IOException {
		/*
		BetRepository betrepo = new BetRepository();
		betrepo.updateBet();
		List<Bet> bets;
		if(selectedDate.equals("today")){
			System.out.println("today");
			LocalDate date = LocalDate.now();
			String formattedDate = date.format(DateTimeFormatter.ofPattern("dd.MM"));
			bets = betrepo.filterBetsByString(formattedDate);
			//add "soccer_germany_bundesliga" string search
		}
		else{
			System.out.println("not today");
			bets = betrepo.filterBetsByString(selectedDate);
		}
		model.addAttribute("bets", bets);
		model.addAttribute("title", "Bundesliga");
		model.addAttribute("selectedDate", selectedDate);
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());

		 */
		return SOCCER_CATALOG_VIEW;
	}

	@GetMapping("bundesliga_2/")
	public String bundesliga2Catalog(@RequestParam(value = "selectedDate", defaultValue = "today") String selectedDate,Model model) throws IOException {
		/*
		BetRepository betrepo = new BetRepository();
		betrepo.updateBet();
		List<Bet> bets;
		if(selectedDate.equals("today")){
			System.out.println("today");
			LocalDate date = LocalDate.now();
			String formattedDate = date.format(DateTimeFormatter.ofPattern("dd.MM"));
			bets = betrepo.filterBetsByString(formattedDate);
			//add "soccer_germany_bundesliga2" string search
		}
		else{
			System.out.println("not today");
			bets = betrepo.filterBetsByString(selectedDate);
		}
		model.addAttribute("title", "2. Bundesliga");
		model.addAttribute("bets", bets);
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		model.addAttribute("selectedDate", selectedDate);
		 */
		return SOCCER_CATALOG_VIEW;
	}

	@PostMapping("?addCart")
	public void addToCart(@RequestParam("inputAmount") float amount,
						  @RequestParam("homeTeamPrice") double homePrice,
						  @RequestParam("awayTeamPrice") double awayPrice,
						  @RequestParam("drawPrice") double drawPrice,
						  @RequestParam("buttonValue") int button,
						  Model model) throws IOException {

		System.out.println("amount " + amount);
		System.out.println("homePrice " + homePrice);
		System.out.println("awayPrice " + awayPrice);
		System.out.println("drawPrice " + drawPrice);
		System.out.println("buttonValue " + button);
	}

	public String handleInput(@RequestParam("inputAmount") double inputAmount,
							  @RequestParam("homeTeamPrice") double homeTeamPrice,
							  @RequestParam("drawPrice") double drawPrice,
							  @RequestParam("awayTeamPrice") double awayTeamPrice,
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
