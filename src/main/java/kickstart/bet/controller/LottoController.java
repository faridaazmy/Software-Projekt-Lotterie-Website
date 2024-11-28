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
		@RequestParam("number1") Integer number1,
		@RequestParam("number2") Integer number2,
		@RequestParam("number3") Integer number3,
		@RequestParam("number4") Integer number4,
		@RequestParam("number5") Integer number5,
		@RequestParam("number6") Integer number6,
		@RequestParam("superNumber") Integer superNumber,
		@RequestParam("weeks") Integer weeks,
		@ModelAttribute Lotto bets,
		//@RequestParam("lottos") Lotto lottos,
		Model model) {

		List<Integer> numbers=new ArrayList<Integer>();
		numbers.add(number1);
		numbers.add(number2);
		numbers.add(number3);
		numbers.add(number4);
		numbers.add(number5);
		numbers.add(number6);
		numbers.add(superNumber);


		if (numbers.stream().anyMatch(n -> n < 1 || n > 49) || superNumber < 1 || superNumber > 9) {
			model.addAttribute("error", "Ungültige Zahlen eingegeben.");
			return LOTTO_VIEW;
		}

		int[] numbersArray = new int[7];
		numbersArray[0]=number1;
		numbersArray[1]=number2;
		numbersArray[2]=number3;
		numbersArray[3]=number4;
		numbersArray[4]=number5;
		numbersArray[5]=number6;
		numbersArray[6]=superNumber;

		bets.createULotto(numbersArray,"123");
		model.addAttribute("message", "Tipp erfolgreich übermittelt!");
		return LOTTO_VIEW;
	}
	}

