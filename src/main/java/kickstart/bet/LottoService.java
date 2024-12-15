package kickstart.bet;

import kickstart.bet.ULottoService;
import lombok.RequiredArgsConstructor;
import org.javamoney.moneta.Money;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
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

	/**
	 *
	 */
	public void initLotto(){
		List<Lotto> lottoList = getLottoList();
		if(lottoList.isEmpty()|| LocalDateTime.now().isAfter(lottoList.getLast().getEndDate())){
			LocalDateTime lastMondayAtMidnight = LocalDateTime.now()
				.with(TemporalAdjusters.previous(DayOfWeek.SUNDAY))
				.withHour(0)
				.withMinute(0)
				.withSecond(0)
				.withNano(0);
			if(!lottoList.isEmpty()){
				for(ULotto ulotto : lottoList.getLast().getULottos()){
					Random random = new Random();
					Set<Integer> uniqueNumbers = new HashSet<>();

					while (uniqueNumbers.size() < 6) {
						int number = random.nextInt(49) + 1; // 1 bis 49
						uniqueNumbers.add(number);
					}
					int specialNumber = random.nextInt(9) + 1; // 1 bis 9

					// Alle Zahlen in ein Array packen
					int[] result = new int[7];
					int index = 0;

					for (int number : uniqueNumbers) {
						result[index++] = number;
					}

					result[6] = specialNumber;
					ulottoService.ended(result,lottoList.getLast());
				}
			}
			Lotto lotto = new Lotto(Money.of(10,"EUR"), Money.of(10000,"EUR"),"lotto1", lastMondayAtMidnight.plusDays(7));
			betService.createLotto(lotto);
		}


	}



}
