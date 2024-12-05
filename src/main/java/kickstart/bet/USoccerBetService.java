package kickstart.bet;

import lombok.RequiredArgsConstructor;
import org.jmolecules.ddd.annotation.Service;

@RequiredArgsConstructor
@Service
public class USoccerBetService {

	USoccerBetRepo USoccerBetRepo;

	public void save(USoccerBet uSoccerBet){
		USoccerBetRepo.save(uSoccerBet);
	}
}
