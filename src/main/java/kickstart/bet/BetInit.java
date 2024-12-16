package kickstart.bet;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;


import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;

@RequiredArgsConstructor
@Component
public class BetInit {

	private final BetService betService;

	private final ULottoService ulottoService;

	private final LottoService lottoService;

	private static final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");

	@Scheduled(fixedRate = 1000*24*60*60, initialDelay = 0)
	public void updateBets() throws IOException {
		betService.initSoccerBets();
		betService.initSoccerBetsResult();
		betService.payOutSoccerBets();

	}

	@PostConstruct
	public void runOnStartup() throws IOException {
		updateLotto();
	}

	@Scheduled(cron = "0 0 12 * * SUN", zone = "Europe/Berlin")
	public void updateLotto() throws IOException {
		lottoService.initLotto();
	}

}