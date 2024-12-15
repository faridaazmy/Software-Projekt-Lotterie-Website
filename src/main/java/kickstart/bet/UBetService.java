package kickstart.bet;

import kickstart.bet.repository.ULottoRepo;
import kickstart.bet.repository.USoccerBetRepo;
import kickstart.user.data.Consumer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UBetService {

	private final USoccerBetRepo betRepository;
	private final ULottoRepo uLottoRepository;


	public List<UBet> getUBetsbyConsumer(Consumer consumer){
		List<UBet> uBets = new ArrayList<>();

		uBets.addAll(betRepository.findByConsumer(consumer));
		uBets.addAll(uLottoRepository.findByConsumer(consumer));
		return uBets;
	}
}
