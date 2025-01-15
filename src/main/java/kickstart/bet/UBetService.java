package kickstart.bet;

import kickstart.bank.service.CompanyAccountService;
import kickstart.bet.repository.ULottoRepo;
import kickstart.bet.repository.USoccerBetRepo;
import kickstart.user.data.Consumer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UBetService {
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

	public List<UBet> getUSoccerBetsbyConsumer(Consumer consumer) {
		List<UBet> uSoccerBets = new ArrayList<>();

		uSoccerBets.addAll(uSoccerBetRepo.findByConsumer(consumer));
		return uSoccerBets;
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


	//For statistic in admin panel
	public int countLottoTickets() {
	  int countLottoTickets = (int) uLottoRepository.count();
	  
	  return countLottoTickets;
	}

	public double getLottoBetsCost() {
		return uLottoRepository.findAll().stream()
			.mapToDouble(uLotto -> 10)
			.sum();
	}
	

	public int countWinningLottoBets() {
		return (int) uLottoRepository.findAll().stream()
			.filter(uLotto -> uLotto.getWin() > 0)
			.count();
	}

	public double getTotalLottoBetsWins() {
		return uLottoRepository.findAll().stream()
			.mapToDouble(ULotto::getWin)
			.sum();
	}
	
	

	public int countSoccerTickets() {
		int countSoccerTickets = (int) uSoccerBetRepo.count();
		
		return countSoccerTickets;
	  }
	
	
	public double getSoccerBetsCost() {
		
		double soccerBetCost = uSoccerBetRepo.findAll().stream()
			.mapToDouble(USoccerBet::getMoneyBet)
			.sum();
		return soccerBetCost;
	}

	public int countWinningSoccerBets() {
		return (int) uSoccerBetRepo.findAll().stream()
			.filter(uSoccerBet -> uSoccerBet.getWin() > 0) 
			.count();
	}

	public double getTotalSoccerBetsWins() {
		return uSoccerBetRepo.findAll().stream()
			.mapToDouble(USoccerBet::getWin)	
			.sum();
	}
	
	
}
