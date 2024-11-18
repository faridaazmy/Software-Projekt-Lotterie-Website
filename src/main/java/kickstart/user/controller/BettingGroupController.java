package kickstart.user.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class BettingGroupController {


	public String getMembers(){
		//if Role == BettingGroup

		return "welcome";
	}

	public String warnMember(){

		return "welcome";
	}

	public String kickMember(){

		return "welcome";
	}
	//HALLO DARIUS HIER LOL KA OB DAS DUMM IST @KIDUS. METHODE BERECHNET DEN MöGLICHEN GEWINN IM BEISPIEL FüR DIE GEWINNGEMEINSCHAFt
	@PostMapping("/gewinngemeinschaft")
	public String calculateBet(@RequestParam("betAmount") String betAmountStr, Model model) {

		double betAmount = 0.0;
		double possibleWin = 0.0;
		try {
			betAmount = Double.parseDouble(betAmountStr);
			if (betAmount > 0) {
				double multiplier = 1.70;
				possibleWin = betAmount * multiplier;
			} else {
				model.addAttribute("error", "Bitte geben Sie einen positiven Betrag ein.");
			}
		} catch (NumberFormatException e) {
			model.addAttribute("error", "Ungültiger Betrag. Bitte geben Sie eine Zahl ein.");
		}


		model.addAttribute("betAmount", String.format("%.2f", betAmount));
		model.addAttribute("possibleWin", String.format("%.2f", possibleWin));


		return "gewinngemeinschaft";
	}




}
