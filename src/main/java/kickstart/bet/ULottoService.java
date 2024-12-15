package kickstart.bet;

import kickstart.bank.CompanyAccountRepository;
import kickstart.bank.CompanyAccountService;
import kickstart.bank.Transfer;
import kickstart.user.data.Consumer;
import lombok.RequiredArgsConstructor;
import org.javamoney.moneta.Money;
import org.springframework.stereotype.Service;

import javax.money.MonetaryAmount;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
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

	public void save(ULotto uLotto){
		uLottoRepo.save(uLotto);
	}

	public void win(MonetaryAmount winAmount, Consumer consumer) {

	}

	/**
	 * Beendet das Lotto und bewertet die Ergebnisse basierend auf der angegebenen Lotterieziehung.
	 * Aktualisiert den Status jedes ULotto-Eintrags und berechnet die Gewinne.
	 *
	 * @param lotteryDrawing Ein Array von Ganzzahlen, das die Gewinnzahlen der Lotterie darstellt.
	 */
	public void ended(int[] lotteryDrawing, Lotto lotto) {
		lotto.setActive(false); // Markiert das Lotto als inaktiv

		List<ULotto> uLottos = lotto.getULottos();

		for (ULotto bet : uLottos) {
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
			Transfer tranfer = new Transfer(bet.getConsumer(),"lol",LocalDateTime.now(), win.signum());
			companyAccountService.save(tranfer);
		}
	}
}
