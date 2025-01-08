package kickstart.bet.controller;

import kickstart.bet.repository.BetRepository;
import kickstart.bet.Lotto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/results")
@RequiredArgsConstructor
public class ShowResultsController {
	@Autowired

	private final BetRepository betRepository;
	private static final String RESULTS_VIEW = "results";

	@GetMapping("/")
	public String LottoResults(Model model) throws IOException {
		List<Lotto> lottos = betRepository.findAll().stream()
			.filter(lotto -> lotto instanceof Lotto)
			.map(lotto -> (Lotto) lotto)
			.collect(Collectors.toList());

		if (lottos.isEmpty()) {
			System.out.println("No Lotto results found!");
		}

		model.addAttribute("lottos", lottos);
		return RESULTS_VIEW;
	}
}