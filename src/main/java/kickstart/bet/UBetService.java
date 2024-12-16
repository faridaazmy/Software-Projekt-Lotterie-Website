package kickstart.bet;

import kickstart.bet.repository.BetRepository;
import kickstart.bet.repository.SoccerBetResultRepo;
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
	private final BetRepository betRepository;
	private final USoccerBetRepo uSoccerBetRepo;
	private final ULottoRepo uLottoRepository;
	private final LocalDateTime localDateTime = LocalDateTime.now();


	public List<UBet> getUBetsbyConsumer(Consumer consumer){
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
			if(uBet.getID() == id){
				result = uBet;
			}
		}
		return result;
	}

	public void removeUBetById(long id) {
		UBet ubet = getUBetById(id);
		if(ubet instanceof USoccerBet){
			if(localDateTime.isBefore(betRepository.findBetById(ubet.getOriginal().getId()).getLocalCommenceTime().minusMinutes(5))){
				uSoccerBetRepo.delete((USoccerBet) ubet);
			}
			else{
				System.out.println("bet start in 5min its to late");
			}
		}
		if(ubet instanceof ULotto){
			if(localDateTime.isBefore(betRepository.findBetById(ubet.getOriginal().getId()).getEndDate().minusMinutes(5))){
				uLottoRepository.delete((ULotto) ubet);
			}
		}
	}
}
