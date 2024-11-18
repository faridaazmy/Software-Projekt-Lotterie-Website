package kickstart.controller;

import bet.Bet;
import bet.BetRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/lotto")
public class LottoController {
	private static final String LOTTO_VIEW = "lotto";
	private static final String ATTRIBUTE_TIME = "time";
	private static final String ATTRIBUTE_TITLE = "title";


	@GetMapping("/")
	public String soccerCatalog(Model model) throws IOException {
		BetRepository betrepo = new BetRepository();
		betrepo.updateBet();
		List<Bet> bets = betrepo.getBets();
		model.addAttribute("bets", bets);
		model.addAttribute("title", "Fußball");
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		return LOTTO_VIEW;
	}
}
