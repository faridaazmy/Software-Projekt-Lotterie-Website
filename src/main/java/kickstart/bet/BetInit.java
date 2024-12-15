package kickstart.bet;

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
	private final ULottoService uLottoService;

	private static final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");

	@Scheduled(fixedRate = 1000*24*60*60, initialDelay = 0)
	public void updateBets() throws IOException {
		betService.initSoccerBets();
		betService.initSoccerBetsResult();
		betService.payOutSoccerBets();

	}

	@Scheduled(fixedRate = 1000*24*60*60*7, initialDelay = 0)
	public void updateLotto() throws IOException {
		uLottoService.initLotto();
	}

}