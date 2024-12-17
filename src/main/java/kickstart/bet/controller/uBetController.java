package kickstart.bet.controller;

import jakarta.servlet.http.HttpSession;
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
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/history")
@RequiredArgsConstructor

public class uBetController {
	private final ConsumerService consumerService;
	private final UBetService ubetService;
	private static final String HISTORY_VIEW = "ubets";
	private static final String LOTTOEDIT_VIEW = "editbet";
	private final BetRepository betRepository;


	@GetMapping("/")
	public String historyOverview(Model model, Principal principal) throws IOException {
		List<UBet> uBets = ubetService.getUBetsbyConsumer(consumerService.getConsumer(principal.getName()));
		model.addAttribute("ubets", uBets);
		model.addAttribute("title", "Hello " + principal.getName());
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
