package kickstart.bet;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ULottoService {

	private final ULottoRepo uLottoRepo;

	public void save(ULotto uLotto){
		uLottoRepo.save(uLotto);
	}
}
