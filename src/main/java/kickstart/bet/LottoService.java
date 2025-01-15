package kickstart.bet;

import kickstart.bet.ULottoService;
import kickstart.bet.repository.BetRepository;
import lombok.RequiredArgsConstructor;
import org.javamoney.moneta.Money;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class LottoService {

	private final BetRepository betRepository;

	private final BetService betService;

	private final ULottoService ulottoService;

	public List<Lotto> getLottoList() {
		return betRepository.findAll().stream()
			.filter(lotto -> lotto instanceof Lotto)
			.map(lotto -> (Lotto) lotto)
			.collect(Collectors.toList());
	}

	public void initLotto() {
		List<Lotto> lottoList = getLottoList();
		LocalDateTime currentTime = TimeManager.getInstance().getCurrentTime(); // Manipulierte Zeit nutzen

		if (lottoList.isEmpty() || currentTime.isAfter(lottoList.getLast().getEndDate())) {
			LocalDateTime lastMondayAtMidnight = currentTime
				.with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY))
				.withHour(0)
				.withMinute(0)
				.withSecond(0)
				.withNano(0);


			Lotto lotto = new Lotto(Money.of(10, "EUR"), Money.of(10000, "EUR"), "lotto1", lastMondayAtMidnight.plusDays(7));
			betService.createLotto(lotto);

			if (!lottoList.isEmpty()) {
				Random random = new Random();
				Set<Integer> uniqueNumbers = new HashSet<>();

				while (uniqueNumbers.size() < 6) {
					int number = random.nextInt(49) + 1;
					uniqueNumbers.add(number);
				}
				int specialNumber = random.nextInt(9) + 1;

				List<Integer> uniqueNumbersList = new ArrayList<>(uniqueNumbers);
				uniqueNumbersList.add(specialNumber);

				if(lottoList.getLast().isTesting()){
					uniqueNumbersList = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 6));
					lottoList.getLast().setWinningNumbers(uniqueNumbersList);
					ulottoService.ended(uniqueNumbersList, lottoList.getLast());
				}
				else{
					lottoList.getLast().setWinningNumbers(uniqueNumbersList);
					ulottoService.ended(uniqueNumbersList, lottoList.getLast());
				}

				lottoList.removeLast();
			}
		}
	}
}
