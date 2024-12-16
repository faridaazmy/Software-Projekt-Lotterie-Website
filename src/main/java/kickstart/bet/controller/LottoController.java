package kickstart.bet.controller;

import kickstart.bet.*;
import kickstart.user.data.Consumer;
import kickstart.user.service.ConsumerService;
import kickstart.user.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.javamoney.moneta.Money;
import org.salespointframework.useraccount.UserAccount;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.availability.ApplicationAvailabilityAutoConfiguration;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.WebApplicationContext;

import java.io.IOException;
import java.security.Principal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/lotto")
@RequiredArgsConstructor
public class LottoController {
	private static final String LOTTO_VIEW = "lotto";
	private static final String ATTRIBUTE_TIME = "time";
	private final ULottoService ulottoService;
	private final BetRepository betRepository;
	private final ConsumerService consumerService;
	private final LottoService lottoService;

	@GetMapping("/")
	public String LottoCatalog(Model model) throws IOException {
		List<Lotto> lottos = lottoService.getLottoList();
		Lotto lotto = lottos.getLast();
		lottos.remove(lotto);
		model.addAttribute("bets", lotto);
		model.addAttribute("title", "Lotto");
		model.addAttribute(ATTRIBUTE_TIME, LocalDateTime.now());
		LocalDateTime currentTime = TimeManager.getInstance().getCurrentTime();
		model.addAttribute("currentTime", currentTime);


		return LOTTO_VIEW;
	}
	
	@PostMapping("/submit")
	public String submitLotto(
		@RequestParam("superNumber") int superNumber,
		@RequestParam("weeks") Integer weeks,
		@ModelAttribute Lotto bets,
		Principal principal,
		@RequestParam(name="selectedNumbers", required = false) List<Integer> selectedNumbers,
 		Model model) {

		bets= (Lotto) betRepository.findAll().filter(b -> b instanceof Lotto).toList().getLast();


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
		ULotto ulotto = new ULotto(bets, selectedNumbersArray, consumerService.getConsumer(principal.getName()));
		ulottoService.save(ulotto);
		model.addAttribute("message", "Tipp erfolgreich übermittelt!");
		LocalDateTime currentTime = TimeManager.getInstance().getCurrentTime();
		model.addAttribute("currentTime", currentTime);
		List<Lotto> lottos = lottoService.getLottoList();
		Lotto lotto = lottos.getLast();
		lottos.remove(lotto);
		model.addAttribute("bets", lotto);
		return LOTTO_VIEW;
	}
	}

