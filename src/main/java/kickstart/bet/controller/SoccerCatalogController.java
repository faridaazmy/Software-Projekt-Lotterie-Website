package kickstart.bet.controller;

import kickstart.bank.service.CompanyAccountService;
import kickstart.bet.BetService;
import kickstart.bet.SoccerBet;
import kickstart.bet.USoccerBet;
import kickstart.bet.repository.BetRepository;
import kickstart.bet.repository.USoccerBetRepo;
import kickstart.user.data.Consumer;
import kickstart.user.service.BettingGroupService;
import kickstart.user.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.salespointframework.catalog.Product;
import org.salespointframework.useraccount.Role;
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
public class SoccerCatalogController {
	private static final String SOCCER_CATALOG_VIEW = "soccerCatalog";
	private static final String ATTRIBUTE_TIME = "time";
	private static final String ATTRIBUTE_TITLE = "title";
	private final BetRepository betRepository;
	private final BetService betService;
	private final USoccerBetRepo uSoccerBetRepo;
	private final ConsumerService consumerService;
	private final CompanyAccountService transferService;

	private String decode_alert_type(int alert_type) {
		return switch (alert_type) {
			case 0 -> "Sie haben nicht genügend Guthaben.";
			case 1 -> "Sie müssen mindestens 0.50 EURO setzen.";
			case 2 -> "Ihre Wette ist eingegangen.";
			default -> "error";
		};
	}

	@GetMapping("all/")
	public String soccerCatalog(@RequestParam(value = "selectedDate", defaultValue = "today") String selectedDate, @RequestParam(value = "a", defaultValue = "false") boolean alert, @RequestParam(value = "at", required = false, defaultValue = "0") int alert_type, Model model) throws IOException {
		List<SoccerBet> bets = betService.findSoccerBets();
		boolean lockBet = false;
		String message = decode_alert_type(alert_type);
		if (selectedDate.equals("today")) {
			LocalDate date = LocalDate.now();
			String formattedDate = date.format(DateTimeFormatter.ofPattern("dd.MM"));
			lockBet = true;
			bets = bets.stream().filter(bet -> formattedDate.equals(bet.getLocalCommenceTime().format(DateTimeFormatter.ofPattern("dd.MM")))).collect(Collectors.toList());
		} else {
			bets = bets.stream().filter(bet -> selectedDate.equals(bet.getLocalCommenceTime().format(DateTimeFormatter.ofPattern("dd.MM")))).collect(Collectors.toList());
		}
		model.addAttribute("bets", bets);
		model.addAttribute("message", message);
		model.addAttribute("selectedDate", selectedDate);
		model.addAttribute("lockBet", lockBet);
		model.addAttribute("money_alert", alert);
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		return SOCCER_CATALOG_VIEW;
	}


	@GetMapping("bundesliga/")
	public String bundesligaCatalog(@RequestParam(value = "selectedDate", defaultValue = "today") String selectedDate, @RequestParam(value = "a", defaultValue = "false") boolean alert, @RequestParam(value = "at", required = false, defaultValue = "0") int alert_type, Model model) throws IOException {
		String sportKey = "soccer_germany_bundesliga";
		boolean lockBet = false;
		String message = decode_alert_type(alert_type);
		List<SoccerBet> bets = betService.findSoccerBets();
		bets = bets.stream().filter(bet -> sportKey.equals(bet.getSportKey())).collect(Collectors.toList());
		if (selectedDate.equals("today")) {
			LocalDate date = LocalDate.now();
			String formattedDate = date.format(DateTimeFormatter.ofPattern("dd.MM"));
			lockBet = true;
			bets = bets.stream().filter(bet -> sportKey.equals(bet.getSportKey())).filter(bet -> formattedDate.equals(bet.getLocalCommenceTime().format(DateTimeFormatter.ofPattern("dd.MM")))).collect(Collectors.toList());
		} else {
			bets = bets.stream().filter(bet -> sportKey.equals(bet.getSportKey())).filter(bet -> selectedDate.equals(bet.getLocalCommenceTime().format(DateTimeFormatter.ofPattern("dd.MM")))).collect(Collectors.toList());

		}
		model.addAttribute("message", message);
		model.addAttribute("bets", bets);
		model.addAttribute("soccerbet", new SoccerBet());
		model.addAttribute("money_alert", alert);
		model.addAttribute("title", "Bundesliga");
		model.addAttribute("selectedDate", selectedDate);
		model.addAttribute("lockBet", lockBet);
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		return SOCCER_CATALOG_VIEW;
	}


	@GetMapping("bundesliga_2/")
	public String bundesliga2Catalog(@RequestParam(value = "selectedDate", defaultValue = "today") String selectedDate, @RequestParam(value = "a", defaultValue = "false") boolean alert, @RequestParam(value = "at", required = false, defaultValue = "0") int alert_type, Model model) throws IOException {
		String sportKey = "soccer_germany_bundesliga2";
		boolean lockBet = false;
		String message = decode_alert_type(alert_type);
		List<SoccerBet> bets = betService.findSoccerBets();
		bets = bets.stream().filter(bet -> sportKey.equals(bet.getSportKey())).collect(Collectors.toList());
		if (selectedDate.equals("today")) {
			LocalDate date = LocalDate.now();
			String formattedDate = date.format(DateTimeFormatter.ofPattern("dd.MM"));
			bets = bets.stream().filter(bet -> sportKey.equals(bet.getSportKey())).filter(bet -> formattedDate.equals(bet.getLocalCommenceTime().format(DateTimeFormatter.ofPattern("dd.MM")))).collect(Collectors.toList());
			lockBet = true;
		} else {
			bets = bets.stream().filter(bet -> sportKey.equals(bet.getSportKey())).filter(bet -> selectedDate.equals(bet.getLocalCommenceTime().format(DateTimeFormatter.ofPattern("dd.MM")))).collect(Collectors.toList());
		}
		model.addAttribute("bets", bets);
		model.addAttribute("message", message);
		model.addAttribute("money_alert", alert);
		model.addAttribute("title", "2. Bundesliga");
		model.addAttribute("selectedDate", selectedDate);
		model.addAttribute("lockBet", lockBet);
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		return SOCCER_CATALOG_VIEW;
	}

	@PostMapping("/{league}/bet/")
	public String buy(
		@PathVariable("league") String league,
		@RequestParam(value = "selectedDate", required = false, defaultValue = "today") String selectedDate,
		@RequestParam("id") Product.ProductIdentifier id,
		@RequestParam("buttonValue") int button,
		@RequestParam("inputAmount") double amount,
		Principal principal,
		Model model) throws IOException {
		SoccerBet bet = betRepository.findBetById(id);
		Consumer consumer = consumerService.getConsumer(principal.getName());
		USoccerBet userBet = new USoccerBet(amount, bet, button, consumer);
		if (amount <= 0.5) {
			return "redirect:/soccer/" + league + "/?a=true&selectedDate=" + selectedDate + "&at=1";
		}
		if (consumer.getUserAccount().hasRole(Role.of("ROLE_BETTING_GROUP"))) {
			uSoccerBetRepo.save(new USoccerBet(0, bet, button, consumer));
			return "redirect:/soccer/" + league + "/?a=true&at=2&selectedDate=" + selectedDate;
		}
		if (transferService.pay(consumer, amount)) {
			uSoccerBetRepo.save(userBet);
			return "redirect:/soccer/" + league + "/?a=true&at=2&selectedDate=" + selectedDate;
		}
		return "redirect:/soccer/" + league + "/?a=true&at=2&selectedDate=" + selectedDate;
	}


	/**
	 * Populate the model with common attributes.
	 *
	 * @param model    Model object to add attributes to.
	 * @param titleKey The key for the title attribute.
	 */
	private void populateModel(Model model, String titleKey) {
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		model.addAttribute(ATTRIBUTE_TITLE, titleKey);
	}

	@GetMapping("/**")
	public String handleUnknownPath(Model model) {
		populateModel(model, "soccerBet.error.title");
		return "custom-error"; // Assuming you have an error view template
	}

}

