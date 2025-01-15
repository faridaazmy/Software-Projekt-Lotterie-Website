package kickstart.bet.controller;

import kickstart.bet.BetInit;
import kickstart.bet.BetService;
import kickstart.bet.LottoService;
import kickstart.bet.TimeManager;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.time.LocalDateTime;

@Controller
@RequiredArgsConstructor
public class TimeManipulationController {

	private static final String TIME_VIEW = "TimeManipulation";

	private final LottoService lottoService;

	private final BetInit betInit;

	@GetMapping("/time")
	public String getCurrentTime(Model model) {
		// Aktuelle Zeit aus dem TimeManager abrufen
		LocalDateTime currentTime = TimeManager.getInstance().getCurrentTime();
		model.addAttribute("currentTime", currentTime);
		return TIME_VIEW;
	}

	@PostMapping("/advance-day")
	public String advanceOneDay(@RequestParam(value = "test",defaultValue = "false") boolean test, Model model) throws IOException {
		// Zeit im TimeManager um einen Tag vorspulen
		TimeManager.getInstance().advanceOneDay();
		lottoService.getLottoList().getLast().setTesting(test);
		betInit.updateLotto();
		betInit.updateBets();
		LocalDateTime currentTime = TimeManager.getInstance().getCurrentTime();
		model.addAttribute("currentTime", currentTime);
		System.out.println("Aktuelle Zeit nach Vorspulen: " + currentTime);
		return TIME_VIEW;
	}
}
