package kickstart.bet.controller;

import kickstart.bet.ClockConfig;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDateTime;

@Controller
public class TimeManipulationController {

	private final ClockConfig clockConfig;

	private final static String TIME_VIEW ="TimeManipulation";

	public TimeManipulationController(ClockConfig clockConfig) {
		this.clockConfig = clockConfig;
	}

	@GetMapping("/time")
	public String getCurrentTime(Model model) {
		// Aktuelle Zeit basierend auf manipuliertem Clock-Bean
		LocalDateTime currentTime = LocalDateTime.now(clockConfig.clock());
		model.addAttribute("currentTime", currentTime);
		return TIME_VIEW; // Name der HTML-Datei
	}

	@PostMapping("/advance-day")
	public String advanceOneDay(Model model) {
		// Zeit um einen Tag vorspulen
		clockConfig.advanceOneDay();
		LocalDateTime currentTime = LocalDateTime.now(clockConfig.clock());
		model.addAttribute("currentTime", currentTime);
		return TIME_VIEW; // Zurück zur Startseite
	}
}