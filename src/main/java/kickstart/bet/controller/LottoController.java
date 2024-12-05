package kickstart.bet.controller;

import kickstart.bet.*;
import lombok.RequiredArgsConstructor;
import org.javamoney.moneta.Money;
import org.springframework.beans.factory.annotation.Autowired;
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
@RequiredArgsConstructor
public class LottoController {
	private static final String LOTTO_VIEW = "lotto";
	private static final String ATTRIBUTE_TIME = "time";
	private static final String ATTRIBUTE_TITLE = "title";
	private final ApplicationAvailabilityAutoConfiguration applicationAvailabilityAutoConfiguration;
	private final WebApplicationContext webApplicationContext;
	private final BetService betService;
	private final ULottoService ulottoService;
	private final BetRepository betRepository;


	@GetMapping("/")
	public String LottoCatalog(Model model) throws IOException {

		//BetRepository betrepo = new BetRepository();
		//betrepo.updateBet();
		//List<Lotto> lottos  = betrepo.getLotto();
		Lotto lotto1 = new Lotto(Money.of(10,"EUR"), Money.of(10000,"EUR"),"lotto1", LocalDateTime.now().plusDays(7));
		//lottos.save(lotto1);
		betService.createLotto(lotto1);
		model.addAttribute("bets", lotto1);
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

		bets= (Lotto) betRepository.findAll().filter(b -> b instanceof Lotto).toList().getLast();

		System.out.println(bets);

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
		ULotto ulotto = new ULotto(bets, selectedNumbersArray,"123");
		ulottoService.save(ulotto);
		//bets.createULotto(selectedNumbersArray,"123");
		model.addAttribute("message", "Tipp erfolgreich übermittelt!");
		return LOTTO_VIEW;
	}
	}

