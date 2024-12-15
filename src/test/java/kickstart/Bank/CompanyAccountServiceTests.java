package kickstart.Bank;



import kickstart.bank.CompanyAccountRepository;
import kickstart.bank.CompanyAccountService;
import kickstart.bank.Transfer;
import kickstart.bank.Type;
import kickstart.user.data.Consumer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;


public class CompanyAccountServiceTests {

	@Mock
	private CompanyAccountRepository companyAccountRepository;

	@InjectMocks
	private CompanyAccountService companyAccountService;

	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	public void testSafeTransfer() {
		Consumer sender = mock(Consumer.class);

		Transfer newTransfer = new Transfer(sender, Type.DEPOSIT, LocalDateTime.of(2023, 12, 4, 10, 0), 100);

		companyAccountRepository.save(newTransfer);

		verify(companyAccountRepository).save(newTransfer);
	}

	@Test
	public void testFindAll() {
		companyAccountRepository.findAll();
		verify(companyAccountRepository).findAll();
	}

	@Test
	public void testFindBySender() {
		Consumer sender = mock(Consumer.class);

		Transfer newTransfer = new Transfer(sender, Type.DEPOSIT, LocalDateTime.of(2023, 12, 4, 10, 0), 100);
		Transfer newTransfer2 = new Transfer(sender, Type.DEPOSIT, LocalDateTime.of(2023, 12, 4, 10, 0), 100);

		List<Transfer> transfers = new ArrayList<>();

		transfers.add(newTransfer);
		transfers.add(newTransfer2);
		companyAccountRepository.save(newTransfer);
		companyAccountRepository.save(newTransfer2);

		when(companyAccountRepository.findBySender(sender)).thenReturn(transfers);
		List<Transfer> found = companyAccountService.findBySender(sender);

		assert(found.equals(transfers));


	}

	@Test
	public void testBalance(){
		Consumer sender = mock(Consumer.class);

		Transfer newTransfer = new Transfer(sender, Type.DEPOSIT, LocalDateTime.of(2023, 12, 4, 10, 0), 100);
		Transfer newTransfer2 = new Transfer(sender, Type.DEPOSIT, LocalDateTime.of(2023, 12, 4, 10, 0), 100);

		List<Transfer> transfers = new ArrayList<>();

		transfers.add(newTransfer);
		transfers.add(newTransfer2);

		companyAccountRepository.save(newTransfer);
		companyAccountRepository.save(newTransfer2);

		when(companyAccountRepository.findAll()).thenReturn(transfers);

		assert(companyAccountService.balance() == 200);

	}

	@Test
	public void testBalanceOfSender(){
		Consumer sender = mock(Consumer.class);

		Transfer newTransfer = new Transfer(sender, Type.DEPOSIT, LocalDateTime.of(2023, 12, 4, 10, 0), 100);
		Transfer newTransfer2 = new Transfer(sender, Type.DEPOSIT, LocalDateTime.of(2023, 12, 4, 10, 0), 100);

		List<Transfer> transfers = new ArrayList<>();

		transfers.add(newTransfer);
		transfers.add(newTransfer2);

		companyAccountRepository.save(newTransfer);
		companyAccountRepository.save(newTransfer2);

		when(companyAccountRepository.findBySender(sender)).thenReturn(transfers);

		assert(companyAccountService.balanceOfSender(sender) == 200);

	}

	@Test
	public void testBalanceOfSenderNoTransfers(){
		Consumer sender = mock(Consumer.class);

		List<Transfer> transfers = new ArrayList<>();

		when(companyAccountRepository.findBySender(sender)).thenReturn(transfers);

		assert(companyAccountService.balanceOfSender(sender) == 0);

	}

}
