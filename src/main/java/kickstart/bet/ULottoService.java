package kickstart.bet;

import kickstart.bank.CompanyAccountRepository;
import kickstart.bank.Transfer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.money.MonetaryAmount;
import java.time.LocalDateTime;

@RequiredArgsConstructor
@Service
public class ULottoService {

	private final CompanyAccountRepository companyAccountRepository;

	private final ULottoRepo uLottoRepo;

	public void save(ULotto uLotto){
		uLottoRepo.save(uLotto);
	}
}
