package kickstart.bet;

import kickstart.bank.CompanyAccountRepository;
import kickstart.bank.CompanyAccountService;
import kickstart.bank.Transfer;
import kickstart.bet.repository.BetRepository;
import kickstart.bet.repository.ULottoRepo;
import kickstart.user.data.Consumer;
import kickstart.user.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.javamoney.moneta.Money;
import org.springframework.stereotype.Service;

import javax.money.MonetaryAmount;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ULottoService {

	private final CompanyAccountService companyAccountService;

	private final CompanyAccountRepository companyAccountRepository;

	private final ULottoRepo uLottoRepo;

	private final BetService betService;

	private final BetRepository betRepository;
	private final ConsumerService consumerService;

	public void save(ULotto uLotto){
		uLottoRepo.save(uLotto);
	}

	/**
	 * Beendet das Lotto und bewertet die Ergebnisse basierend auf der angegebenen Lotterieziehung.
	 * Aktualisiert den Status jedes ULotto-Eintrags und berechnet die Gewinne.
	 *
	 * @param lotteryDrawing Ein Array von Ganzzahlen, das die Gewinnzahlen der Lotterie darstellt.
	 */
	public void ended(int[] lotteryDrawing, Lotto lotto) {

		lotto.setActive(false); // Markiert das Lotto als inaktiv

		/*List<ULotto> uLottos = uLottoRepo.findByConsumer(consumer)
			.stream()
			.filter(ubet -> ubet instanceof ULotto) // Filtert nur ULotto-Instanzen
			.map(ubet -> (ULotto) ubet) // Castet die gefilterten Objekte zu ULotto
			.toList();

		for (ULotto bet : uLottos) {
			bet.setWin(10);
			int[] details = bet.getDetails();
			int correct = 0;
			boolean superCorrect = false;

			for (int i = 0; i < 6; i++) {
				if (details[i] == lotteryDrawing[i]) {
					correct++;
				}
			}
			if (details[6] == lotteryDrawing[6]) {
				superCorrect = true;
			}

			Money win = switch (correct) {
				case 2 -> Money.of(3, "EUR");
				case 3 -> Money.of(6, "EUR");
				case 4 -> Money.of(50, "EUR");
				case 5 -> Money.of(5000, "EUR");
				case 6 -> Money.of(8000000, "EUR");
				default -> Money.of(0, "EUR");
			};

			if (superCorrect) {
				win =win.multiply(2);
			}

			companyAccountService.save(new Transfer(bet.getConsumer(),"lol",LocalDateTime.now(), win.signum()));*/
		}
	}

