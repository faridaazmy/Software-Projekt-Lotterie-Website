package kickstart.bet.controller;

import kickstart.bet.Lotto;
import kickstart.bet.UBet;
import kickstart.bet.UBetService;
import kickstart.user.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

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

	@GetMapping("/")
	public String historyOverview(Model model, Principal principal) throws IOException {
		List<UBet> uBets = ubetService.getUBetsbyConsumer(consumerService.getConsumer(principal.getName()));
		model.addAttribute("ubets", uBets);
		model.addAttribute("title", "Hello " + principal.getName());
		return HISTORY_VIEW;
	}



}
