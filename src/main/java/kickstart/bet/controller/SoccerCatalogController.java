package kickstart.bet.controller;

import kickstart.bet.*;
import kickstart.bet.repository.BetRepository;
import kickstart.bet.repository.USoccerBetRepo;
import kickstart.user.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.javamoney.moneta.Money;
import org.salespointframework.catalog.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
	private final USoccerBetRepo uSoccerBetRepo;
	private final ConsumerService consumerService;

	@GetMapping("all/")
	public String soccerCatalog(@RequestParam(value = "selectedDate", defaultValue = "today") String selectedDate,Model model) throws IOException {
		List<SoccerBet> bets = betRepository.findAll().stream()
			.filter(bet -> bet instanceof SoccerBet)// Filter SoccerBet instances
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
		model.addAttribute("selectedDate", selectedDate);
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		return SOCCER_CATALOG_VIEW;
	}


	@GetMapping("bundesliga/")
	public String bundesligaCatalog(@RequestParam(value = "selectedDate", defaultValue = "today") String selectedDate,Model model) throws IOException {
		String sportKey = "soccer_germany_bundesliga";
		//betService.updateBets();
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
		model.addAttribute("soccerbet", new SoccerBet());
		model.addAttribute("title", "Bundesliga");
		model.addAttribute("selectedDate", selectedDate);
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		return SOCCER_CATALOG_VIEW;
	}


	@GetMapping("bundesliga_2/")
	public String bundesliga2Catalog(@RequestParam(value = "selectedDate", defaultValue = "today") String selectedDate,Model model) throws IOException {
		String sportKey = "soccer_germany_bundesliga2";
		boolean lockBet = false;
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
			lockBet = true;
		}
		else{
			System.out.println("not today");
			System.out.println(selectedDate);
			bets = bets.stream().filter(bet -> sportKey.equals(bet.getSportKey())).filter(bet -> selectedDate.equals(bet.getLocalCommenceTime().format(DateTimeFormatter.ofPattern("dd.MM"))) ).collect(Collectors.toList());
		}
		model.addAttribute("bets", bets);
		model.addAttribute("title", "2. Bundesliga");
		model.addAttribute("selectedDate", selectedDate);
		model.addAttribute("lockBet", lockBet);
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		return SOCCER_CATALOG_VIEW;
	}
	@PostMapping("/{league}/bet/")
	public String buy(
		@PathVariable("league") String league,
		@RequestParam("id") Product.ProductIdentifier id,
		@RequestParam("buttonValue") int button,
		@RequestParam("inputAmount") double amount,
		Principal principal,
		Model model) throws IOException {
		SoccerBet bet = betRepository.findBetById(id);
		USoccerBet userBet = new USoccerBet(Money.of(amount, "EUR"), bet, button, consumerService.getConsumer(principal.getName()));
		uSoccerBetRepo.save(userBet);

		return "redirect:/soccer/" + league + "/";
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

