package kickstart.bet;

import kickstart.bank.CompanyAccountService;
import kickstart.bet.repository.BetRepository;
import kickstart.bet.repository.ULottoRepo;
import kickstart.bet.repository.USoccerBetRepo;
import kickstart.user.data.Consumer;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UBetService {
	@Autowired
	private final USoccerBetRepo uSoccerBetRepo;
	private final ULottoRepo uLottoRepository;
	private final LocalDateTime localDateTime = TimeManager.getInstance().getCurrentTime();
	private final CompanyAccountService companyAccountService;


	public List<UBet> getUBetsbyConsumer(Consumer consumer) {
		List<UBet> uBets = new ArrayList<>();

		uBets.addAll(uSoccerBetRepo.findByConsumer(consumer));
		uBets.addAll(uLottoRepository.findByConsumer(consumer));
		return uBets;
	}

	public UBet getUBetById(long id) {
		List<UBet> uBets = new ArrayList<>();
		uBets.addAll(uSoccerBetRepo.findAll());
		uBets.addAll(uLottoRepository.findAll());
		UBet result = null;

		for (UBet uBet : uBets) {
			if (uBet.getID() == id) {
				result = uBet;
			}
		}
		return result;
	}

	public ULotto getULottoById(long id) {
		List<ULotto> uLottos = uLottoRepository.findAll();
		for (ULotto uLotto : uLottos) {
			if (uLotto.getID() == id) {
				return uLotto;
			}
		}
		return null; // Kein passendes ULotto-Objekt gefunden
	}

	public boolean removeUBetById(long id) {
		UBet ubet = getUBetById(id);
		if (ubet instanceof USoccerBet) {
			if (localDateTime.isBefore(ubet.getOriginal().getEndDate().minusMinutes(5))) {
				uSoccerBetRepo.delete((USoccerBet) ubet);
				companyAccountService.deposit(ubet.getConsumer(), ((USoccerBet) ubet).getMoneyBet());
				return true;
			} else {
				System.out.println("Soccer game starts in 5min -> its to late");
				return false;
			}
		}
		if (ubet instanceof ULotto) {
			if (localDateTime.isBefore(ubet.getOriginal().getEndDate().minusMinutes(5))) {
				uLottoRepository.delete((ULotto) ubet);
				companyAccountService.deposit(ubet.getConsumer(), 10);
				return true;
			}
			else{
				System.out.println("Lotto numbers will be drawn in 5min -> its to late");
				return false;
			}
		}
		return false;
	}
}
