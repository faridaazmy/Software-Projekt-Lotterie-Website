package kickstart.bet.controller;

import kickstart.bet.BetRepository;
import kickstart.bet.Lotto;
import org.javamoney.moneta.Money;
import org.springframework.boot.autoconfigure.availability.ApplicationAvailabilityAutoConfiguration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.WebApplicationContext;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/lotto")
public class LottoController {
	private static final String LOTTO_VIEW = "lotto";
	private static final String ATTRIBUTE_TIME = "time";
	private static final String ATTRIBUTE_TITLE = "title";
	private final ApplicationAvailabilityAutoConfiguration applicationAvailabilityAutoConfiguration;
	private final WebApplicationContext webApplicationContext;

	public LottoController(ApplicationAvailabilityAutoConfiguration applicationAvailabilityAutoConfiguration, WebApplicationContext webApplicationContext) {
		this.applicationAvailabilityAutoConfiguration = applicationAvailabilityAutoConfiguration;
		this.webApplicationContext = webApplicationContext;
	}


	@GetMapping("/")
	public String LottoCatalog(Model model) throws IOException {

		//BetRepository betrepo = new BetRepository();
		//betrepo.updateBet();
		//List<Lotto> lottos  = betrepo.getLotto();
		BetRepository lottos = webApplicationContext.getBean(BetRepository.class);
		Lotto lotto1 = new Lotto(Money.of(10,"EUR"), Money.of(10000,"EUR"),"lotto1", LocalDateTime.now().plusDays(7));
		lottos.save(lotto1);
		model.addAttribute("bets", lottos.findAll().stream().toList().getLast());
		model.addAttribute("title", "Lotto");
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());


		return LOTTO_VIEW;
	}

	@PostMapping("/submit")
	public String submitLotto(
		@RequestParam("superNumber") int superNumber,
		@RequestParam("weeks") Integer weeks,
		@ModelAttribute Lotto bets,
		@RequestParam(name="selectedNumbers", required = false) List<Integer> selectedNumbers,
 		Model model) {

		if (selectedNumbers == null || selectedNumbers.isEmpty()) {
			model.addAttribute("error", "Du musst Zahlen auswählen.");
			return LOTTO_VIEW;
		}

		if (selectedNumbers.size() != 6) {
			model.addAttribute("error", "Du musst genau 6 Zahlen auswählen.");
			return LOTTO_VIEW;
		}

		int[] selectedNumbersArray = new int[selectedNumbers.size()+1];
		for (int i = 0; i < selectedNumbers.size(); i++) {
			selectedNumbersArray[i] = selectedNumbers.get(i);
		}

		selectedNumbersArray[selectedNumbers.size()] = superNumber;

		bets.createULotto(selectedNumbersArray,"123");
		model.addAttribute("message", "Tipp erfolgreich übermittelt!");
		return LOTTO_VIEW;
	}
	}

