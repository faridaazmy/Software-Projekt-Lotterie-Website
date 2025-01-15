package kickstart.bet.controller;

import jakarta.servlet.http.HttpSession;
import kickstart.bet.*;
import kickstart.bet.repository.ULottoRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RequestMapping("/editbet")
@Controller
public class EditBetController {
	private static final String LOTTOEDIT_VIEW = "editbet";
	private final LottoService lottoService;
	private final UBetService ubetService;
	private final ULottoRepo uLottoRepo;

	@GetMapping("/")
	public String showEditPage(HttpSession session, Model model) {
		Long id = (Long) session.getAttribute("editBetId");
		List<Lotto> lottos = lottoService.getLottoList();
		Lotto lotto = lottos.getLast();
		model.addAttribute("bets", lotto);
		model.addAttribute("currentTime", LocalDate.now());
		return LOTTOEDIT_VIEW;
	}

	@PostMapping("/submit")
	public String editBet(@RequestParam(value = "selectedNumbers", required = false) List<Integer> selectedNumbers,
						  @RequestParam("superNumber") Integer superNumber, HttpSession session,
						  Model model) {

		Long id = (Long) session.getAttribute("editBetId");

		ULotto ulotto = ubetService.getULottoById(id);

		System.out.println(selectedNumbers);

		if (selectedNumbers == null || selectedNumbers.size() < 6) {
			model.addAttribute("error", "Bitte wähle mindestens 6 Zahlen aus.");
			return LOTTOEDIT_VIEW;
		}

		int[] selectedNumbersArray = new int[selectedNumbers.size()+1];
		for (int i = 0; i < selectedNumbers.size(); i++) {
			selectedNumbersArray[i] = selectedNumbers.get(i);
		}
		selectedNumbersArray[selectedNumbers.size()] = superNumber;
		ulotto.setDetails(selectedNumbersArray);


		int details[] = ulotto.getDetails();
		Lotto lotto= (Lotto) ulotto.getOriginal();

		ulotto.setTitle("LOTTO: "+ lotto.getEndDate().format(DateTimeFormatter.ofPattern("dd-MM-yy")) + " | " + details[0] + " | " + details[1] + " | " + details[2] + " | " + details[3] + " | " + details[4] + " | " + details[5] + " | SUPERZAHL: " + details[6] + " STATUS: OFFEN");

		uLottoRepo.save(ulotto);

		List<Lotto> lottos = lottoService.getLottoList();
		Lotto lotti = lottos.getLast();
		model.addAttribute("bets", lotti);

		model.addAttribute("message", "Wetten wurden erfolgreich bearbeitet.");
		return LOTTOEDIT_VIEW;
	}
}

