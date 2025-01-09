package kickstart.bet;

import jakarta.annotation.PostConstruct;
import kickstart.bank.TransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;


import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;

@RequiredArgsConstructor
@Component
public class BetInit {

	private final BetService betService;

	private final ULottoService ulottoService;

	private final LottoService lottoService;
	private final TransferService transferService;

	private static final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");

	@Scheduled(cron = "0 0 1 * * *", zone = "Europe/Berlin")
	public void updateBets() throws IOException {
		betService.initSoccerBets();
		betService.initSoccerBetsResult();
		betService.payOutSoccerBets();
		transferService.payOutBettingGroups();
	}


	@PostConstruct
	public void runOnStartup() throws IOException {
		updateLotto();
		updateBets();
	}

	@Scheduled(cron = "0 0 12 * * SUN", zone = "Europe/Berlin")
	public void updateLotto() throws IOException {
		lottoService.initLotto();
		if(TimeManager.getInstance().getCurrentTime().getDayOfWeek()== DayOfWeek.SUNDAY)
			transferService.payOutLottoGroup();
	}

}