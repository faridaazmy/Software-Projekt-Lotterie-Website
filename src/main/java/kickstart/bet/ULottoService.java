package kickstart.bet;

import kickstart.bank.repository.CompanyAccountRepository;
import kickstart.bank.service.CompanyAccountService;
import kickstart.bet.repository.BetRepository;
import kickstart.bet.repository.ULottoRepo;
import kickstart.user.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.javamoney.moneta.Money;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ULottoService {

	private final CompanyAccountService companyAccountService;

	private final CompanyAccountRepository companyAccountRepository;

	private final ULottoRepo uLottoRepo;

	private final BetRepository betRepository;

	private final ConsumerService consumerService;

	public void save(ULotto uLotto) {
		uLottoRepo.save(uLotto);
	}

	/**
	 * Beendet das Lotto und bewertet die Ergebnisse basierend auf der angegebenen Lotterieziehung.
	 * Aktualisiert den Status jedes ULotto-Eintrags und berechnet die Gewinne.
	 *
	 * @param lotteryDrawing Ein Array von Ganzzahlen, das die Gewinnzahlen der Lotterie darstellt.
	 */
	public void ended(List<Integer> lotteryDrawing, Lotto lotto) {

		lotto.setActive(false); // Markiert das Lotto als inaktiv

		List<ULotto> uLottos = uLottoRepo.findAll().stream().filter(ULotto -> ULotto.getOriginal().equals(lotto)).toList();

		for (ULotto bet : uLottos) {
			int[] details = bet.getDetails();
			int[] detailsnum = Arrays.copyOfRange(details, 0,6);
			int correct = 0;
			boolean superCorrect = false;

			for (int number : detailsnum) {
				if (lotteryDrawing.subList(0, 6).contains(number)) {
					correct++;
				}
			}

			if (details[6] == lotteryDrawing.get(6)) {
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
				win = win.multiply(2);
			}
			bet.setWin(win.getNumber().doubleValue());
			bet.setWeeks(bet.getWeeks() - 1);
			if (bet.getWeeks() != 0) {
				ULotto newulotto = new ULotto(betRepository.findAll().stream()
					.filter(lottos -> lottos instanceof Lotto)
					.map(lottos -> (Lotto) lottos)
					.toList().getLast(), bet.getDetails(), bet.getConsumer(), bet.getWeeks());


				if (companyAccountService.pay(bet.getConsumer(), 10)) {
					uLottoRepo.save(newulotto);
				}

			}
			companyAccountService.payOut(bet.getConsumer(), win.getNumber().doubleValue());
			bet.setTitle("LOTTO: "+ lotto.getEndDate().format(DateTimeFormatter.ofPattern("dd-MM-yy")) + " | " + details[0] + " | " + details[1] + " | " + details[2] + " | " + details[3] + " | " + details[4] + " | " + details[5] + " | SUPERZAHL: " + details[6] + " GEWINNZAHL: " + lotto.getWinningNumbers().get(0) + " | " + lotto.getWinningNumbers().get(1) + " | " + lotto.getWinningNumbers().get(2) + " | " + lotto.getWinningNumbers().get(3) + " | " + lotto.getWinningNumbers().get(4) + " | " + lotto.getWinningNumbers().get(5) + " | " + lotto.getWinningNumbers().get(6) + "  GEWINN: " + win);
			save(bet);
		}
	}
}

