package kickstart.bet.controller;

import kickstart.bet.*;
import kickstart.bet.repository.BetRepository;
import kickstart.bet.repository.USoccerBetRepo;
import kickstart.user.data.Customer;
import kickstart.user.data.CustomerToBettingGroup;
import kickstart.user.service.BettingGroupService;
import kickstart.user.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.javamoney.moneta.Money;
import org.salespointframework.catalog.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/history")
@RequiredArgsConstructor

public class uBetController {
	private final ConsumerService consumerService;
	private final UBetService ubetService;
	private static final String HISTORY_VIEW = "ubets";
	private final BetRepository betRepository;
	private final BettingGroupService bettingGroupService;


	@GetMapping("/")
	public String historyOverview(Model model, Principal principal) throws IOException {
		List<UBet> uBets = ubetService.getUBetsbyConsumer(consumerService.getConsumer(principal.getName()));
		List<CustomerToBettingGroup> groups = ((Customer) consumerService.getConsumer(principal.getName())).getGroups().stream().toList();
		model.addAttribute("groups", groups);
		model.addAttribute("ubets", uBets);
		model.addAttribute("title", principal.getName() + "'s Wettverlauf");
		return HISTORY_VIEW;
	}

	@PostMapping("/revert/")
	public String buy(
		@RequestParam("id") Long id,
		Principal principal,
		Model model) throws IOException {
		ubetService.removeUBetById(id);
		return "redirect:/history/";
	}



}
