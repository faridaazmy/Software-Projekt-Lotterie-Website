package kickstart.bet.controller;

import kickstart.bet.LottoService;
import kickstart.bet.TimeManager;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDateTime;

@Controller
@RequiredArgsConstructor
public class TimeManipulationController {

	private static final String TIME_VIEW = "TimeManipulation";

	private final LottoService lottoService;

	@GetMapping("/time")
	public String getCurrentTime(Model model) {
		// Aktuelle Zeit aus dem TimeManager abrufen
		LocalDateTime currentTime = TimeManager.getInstance().getCurrentTime();
		model.addAttribute("currentTime", currentTime);
		return TIME_VIEW;
	}

	@PostMapping("/advance-day")
	public String advanceOneDay(Model model) {
		// Zeit im TimeManager um einen Tag vorspulen
		TimeManager.getInstance().advanceOneDay();
		lottoService.initLotto();
		LocalDateTime currentTime = TimeManager.getInstance().getCurrentTime();
		model.addAttribute("currentTime", currentTime);
		System.out.println("Aktuelle Zeit nach Vorspulen: " + currentTime);
		return TIME_VIEW;
	}
}
