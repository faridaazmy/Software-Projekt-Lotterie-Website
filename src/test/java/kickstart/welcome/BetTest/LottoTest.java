package kickstart.welcome.BetTest;

import kickstart.bet.*;
import kickstart.bank.Transfer;
import kickstart.bank.CompanyAccountService;
import kickstart.user.data.Consumer;
import kickstart.user.data.Customer;
import kickstart.user.service.ConsumerService;
import org.javamoney.moneta.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.salespointframework.useraccount.UserAccount;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.time.LocalDateTime;
import java.util.List;

import static kickstart.user.data.Role.CUSTOMER;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class LottoTest {

	@Autowired
	private LottoService lottoService;

	@Autowired
	private ULottoService uLottoService;

	@Autowired
	private BetService betService;

	@Autowired
	private ConsumerService consumerService;

	@Autowired
	private CompanyAccountService companyAccountService;

	private Consumer consumer;
	private UserAccount userAccount;

	@BeforeEach
	public void setUp() {
		userAccount = mock(UserAccount.class);
		consumer = new Consumer(userAccount) {};
	}

	@Test
	public void testLottoPayoutOnSunday() {

		// 1. Erstelle einen neuen Kunden
		Consumer consumer1 = consumerService.saveConsumer(consumer);

		// 2. Lottoschein erstellen
		Lotto lotto = new Lotto(
			Money.of(5, "EUR"),
			Money.of(1000, "EUR"),
			"Test Lotto",
			LocalDateTime.now().withHour(23).withMinute(59)
		);
		betService.saveLotto(lotto);

		int[] userNumbers = {1, 2, 3, 4, 5, 6, 7}; // Beispielzahlen
		ULotto uLotto = new ULotto(lotto, userNumbers, consumer);
		uLottoService.save(uLotto);

		// 3. Gewinnermittlung ausführen
		int[] winningNumbers = {1, 2, 3, 8, 9, 10, 7}; // Beispielziehung
		uLottoService.ended(winningNumbers, lotto);

		// 4. Überprüfen, ob die Gewinne als Transfer erstellt wurden
		List<Transfer> transfers = companyAccountService.findBySender(consumer);

		// Sicherstellen, dass ein Transfer erstellt wurde
		assertThat(transfers).hasSize(1);
		Transfer transfer = transfers.getFirst();

		// Prüfen, ob der Gewinnbetrag korrekt ist
		assertThat(transfer.getAmount()).isEqualTo(16000000.0); // Gewinnbetrag
		assertThat(transfer.getSender()).isEqualTo(consumer);  // Überprüfen, ob der Transfer dem richtigen Nutzer zugeordnet ist
	}

}
