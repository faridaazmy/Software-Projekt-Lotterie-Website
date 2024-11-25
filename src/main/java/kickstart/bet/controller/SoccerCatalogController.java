package kickstart.bet.controller;

import kickstart.bet.BetRepository;
import kickstart.bet.BetService;
import kickstart.bet.SoccerBet;
import lombok.RequiredArgsConstructor;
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
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Controller
@RequestMapping("/soccer/") // Base URL for all mappings in this controller
public class SoccerCatalogController{
	private static final String SOCCER_CATALOG_VIEW = "soccerCatalog";
	private static final String ATTRIBUTE_TIME = "time";
	private static final String ATTRIBUTE_TITLE = "title";
	private final BetRepository betRepository;
	private final BetService betService;

	@GetMapping("")
	public String soccerCatalog(@RequestParam(value = "selectedDate", defaultValue = "today") String selectedDate,Model model) throws IOException {
		betService.updateBets();
		List<SoccerBet> bets = betRepository.findAll().stream()
			.filter(bet -> bet instanceof SoccerBet) // Filter SoccerBet instances
			.map(bet -> (SoccerBet) bet)			 // Cast Bet to SoccerBet
			.collect(Collectors.toList());
		if(selectedDate.equals("today")) {
			System.out.println("today");
			LocalDate date = LocalDate.now();
			String formattedDate = date.format(DateTimeFormatter.ofPattern("dd.MM"));
			System.out.println(formattedDate);
			bets = bets.stream().filter(bet -> formattedDate.equals(bet.getLocalCommenceTime().format(DateTimeFormatter.ofPattern("dd.MM"))) ).collect(Collectors.toList());
		}
		else{
			System.out.println("not today");
			System.out.println(selectedDate);
			bets = bets.stream().filter(bet -> selectedDate.equals(bet.getLocalCommenceTime().format(DateTimeFormatter.ofPattern("dd.MM"))) ).collect(Collectors.toList());

		}
		model.addAttribute("bets", bets);
		model.addAttribute("title", "Fußball");
		model.addAttribute("selectedDate", selectedDate);
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		return SOCCER_CATALOG_VIEW;
	}


	@GetMapping("bundesliga/")
	public String bundesligaCatalog(@RequestParam(value = "selectedDate", defaultValue = "today") String selectedDate,Model model) throws IOException {
		String sportKey = "soccer_germany_bundesliga";
		betService.updateBets();
		List<SoccerBet> bets = betRepository.findAll().stream()
			.filter(bet -> bet instanceof SoccerBet) // Filter SoccerBet instances
			.map(bet -> (SoccerBet) bet)			 // Cast Bet to SoccerBet
			.collect(Collectors.toList());
		bets = bets.stream().filter(bet -> sportKey.equals(bet.getSportKey())).collect(Collectors.toList());
		if(selectedDate.equals("today")) {
			System.out.println("today");
			LocalDate date = LocalDate.now();
			String formattedDate = date.format(DateTimeFormatter.ofPattern("dd.MM"));
			System.out.println(formattedDate);
			bets = bets.stream().filter(bet -> sportKey.equals(bet.getSportKey())).filter(bet -> formattedDate.equals(bet.getLocalCommenceTime().format(DateTimeFormatter.ofPattern("dd.MM"))) ).collect(Collectors.toList());
		}
		else{
			System.out.println("not today");
			System.out.println(selectedDate);
			bets = bets.stream().filter(bet -> sportKey.equals(bet.getSportKey())).filter(bet -> selectedDate.equals(bet.getLocalCommenceTime().format(DateTimeFormatter.ofPattern("dd.MM"))) ).collect(Collectors.toList());

		}
		model.addAttribute("bets", bets);
		model.addAttribute("title", "Bundesliga");
		model.addAttribute("selectedDate", selectedDate);
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		return SOCCER_CATALOG_VIEW;
	}

	@GetMapping("bundesliga_2/")
	public String bundesliga2Catalog(@RequestParam(value = "selectedDate", defaultValue = "today") String selectedDate,Model model) throws IOException {
		String sportKey = "soccer_germany_bundesliga2";
		betService.updateBets();
		List<SoccerBet> bets = betRepository.findAll().stream()
			.filter(bet -> bet instanceof SoccerBet) // Filter SoccerBet instances
			.map(bet -> (SoccerBet) bet)			 // Cast Bet to SoccerBet
			.collect(Collectors.toList());
		bets = bets.stream().filter(bet -> sportKey.equals(bet.getSportKey())).collect(Collectors.toList());
		if(selectedDate.equals("today")) {
			System.out.println("today");
			LocalDate date = LocalDate.now();
			String formattedDate = date.format(DateTimeFormatter.ofPattern("dd.MM"));
			System.out.println(formattedDate);
			bets = bets.stream().filter(bet -> sportKey.equals(bet.getSportKey())).filter(bet -> formattedDate.equals(bet.getLocalCommenceTime().format(DateTimeFormatter.ofPattern("dd.MM"))) ).collect(Collectors.toList());
		}
		else{
			System.out.println("not today");
			System.out.println(selectedDate);
			bets = bets.stream().filter(bet -> sportKey.equals(bet.getSportKey())).filter(bet -> selectedDate.equals(bet.getLocalCommenceTime().format(DateTimeFormatter.ofPattern("dd.MM"))) ).collect(Collectors.toList());

		}
		model.addAttribute("bets", bets);
		model.addAttribute("title", "2. Bundesliga");
		model.addAttribute("selectedDate", selectedDate);
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		return SOCCER_CATALOG_VIEW;
	}

	@PostMapping("/Cart")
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
/*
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
*/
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

