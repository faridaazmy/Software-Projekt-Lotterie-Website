package kickstart.bet.controller;

import jakarta.servlet.http.HttpSession;
import kickstart.bet.*;
import kickstart.bet.UBet;
import kickstart.bet.UBetService;
import kickstart.bet.repository.BetRepository;
import kickstart.user.data.Consumer;
import kickstart.user.data.Customer;
import kickstart.user.data.CustomerToBettingGroup;
import kickstart.user.service.BettingGroupService;
import kickstart.user.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.security.Principal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/history")
@RequiredArgsConstructor

public class uBetController {
	@Autowired
	private final ConsumerService consumerService;
	private final UBetService ubetService;
	private static final String HISTORY_VIEW = "ubets";
	private static final String LOTTOEDIT_VIEW = "editbet";
	private final BetRepository betRepository;
	private final BettingGroupService bettingGroupService;


	@GetMapping("/")
	public String historyOverview(Model model, Principal principal) throws IOException {
		Consumer consumer = consumerService.getConsumer(principal.getName());
		List<UBet> uBets = ubetService.getUBetsbyConsumer(consumer);
		if (consumer instanceof Customer) {
			List<CustomerToBettingGroup> groups = ((Customer) consumer).getGroups().stream().toList();
			for(CustomerToBettingGroup group : groups){
				List<UBet> gubets = ubetService.getUBetsbyConsumer(consumerService.getConsumer(group.getBettingGroup().getUserAccount().getUsername()));
				group.getBettingGroup().updateBets(gubets);
				System.out.println(consumerService.getConsumer(group.getBettingGroup().getUserAccount().getUsername()));
			}
			model.addAttribute("groups", groups);
		}
		model.addAttribute("ubets", uBets);
		model.addAttribute("title", principal.getName() + "'s Wettverlauf");
		return HISTORY_VIEW;
	}

	@PostMapping("/revert/")
	public String buy(
		@RequestParam("action") String action,
		Principal principal,
		Model model, HttpSession session) throws IOException {
		Long id = extractId(action);
		if (action.startsWith("bearbeiten-")) {
			session.setAttribute("editBetId", id);
			return "redirect:/editbet/";
		} else if (action.startsWith("stornieren-")) {
			ubetService.removeUBetById(id);
		}
		return "redirect:/history/";
	}

	private Long extractId(String action) {
		String[] parts = action.split("-");
		if (parts.length > 1) {
			try {
				return Long.parseLong(parts[1]);
			} catch (NumberFormatException e) {
				throw new IllegalArgumentException("Ungültige ID: " + action);
			}
		}
		throw new IllegalArgumentException("Ungültiges Action-Format: " + action);
	}


}
