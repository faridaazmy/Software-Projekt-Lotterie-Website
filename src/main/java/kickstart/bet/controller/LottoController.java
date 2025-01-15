package kickstart.bet.controller;

import kickstart.bank.service.CompanyAccountService;
import kickstart.bet.*;
import kickstart.bet.repository.BetRepository;
import kickstart.user.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.salespointframework.useraccount.Role;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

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
	private final CompanyAccountService transferService;

	@PreAuthorize("hasAnyRole('ROLE_CUSTOMER', 'ROLE_BETTING_GROUP')")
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
	@PreAuthorize("hasAnyRole('ROLE_CUSTOMER', 'ROLE_BETTING_GROUP')")
	@PostMapping("/submit")
	public String submitLotto(
		@RequestParam("superNumber") int superNumber,
		@RequestParam("time") Integer time,
		@ModelAttribute Lotto bets,
		Principal principal,
		@RequestParam(name="selectedNumbers", required = false) List<Integer> selectedNumbers,
 		Model model) {

		Lotto bet = (Lotto) betRepository.findAll().filter(b -> b instanceof Lotto).toList().getLast();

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

		int weeks = switch (time){
			case 1 -> 1;
			case 2 -> 4;
			case 3 -> 26;
			case 4 -> 52;
			default -> 0;
		};


		selectedNumbersArray[selectedNumbers.size()] = superNumber;

		if(consumerService.getConsumer(principal.getName()).getUserAccount().hasRole(Role.of("ROLE_BETTING_GROUP"))){
			ULotto ulotto = new ULotto(bet, selectedNumbersArray, consumerService.getConsumer(principal.getName()),weeks);
			ulottoService.save(ulotto);
		} else if(transferService.withdrawal(consumerService.getConsumer(principal.getName()), 10)){
			ULotto ulotto = new ULotto(bet, selectedNumbersArray, consumerService.getConsumer(principal.getName()),weeks);
			ulottoService.save(ulotto);
			model.addAttribute("message", "Tipp erfolgreich übermittelt!");
		}
		else{
			model.addAttribute("error", "Du hast keine 10€ auf deinem Konto.");
		}

		LocalDateTime currentTime = TimeManager.getInstance().getCurrentTime();
		model.addAttribute("currentTime", currentTime);

		model.addAttribute("bets", lottoService.getLottoList().getLast());

		return LOTTO_VIEW;
	}
	}

