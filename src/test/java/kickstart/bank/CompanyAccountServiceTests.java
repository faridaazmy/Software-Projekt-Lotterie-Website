package kickstart.bank;



import kickstart.bank.data.Transfer;
import kickstart.bank.data.Type;
import kickstart.bank.repository.CompanyAccountRepository;
import kickstart.bank.service.CompanyAccountService;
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

	@Test
	public void testWithdrawalWithoutTime(){
		Consumer sender = mock(Consumer.class);
		double amount = 100.0;
		Transfer newTransfer = new Transfer(sender, Type.DEPOSIT, LocalDateTime.now(), amount);
		List<Transfer> transfers = new ArrayList<>();

		transfers.add(newTransfer);

		when(companyAccountRepository.findBySender(any())).thenReturn(transfers);
		companyAccountService.withdrawal(sender, amount);
		verify(companyAccountRepository).save(any());
	}

	@Test
	public void testWithdrawalWithTime(){
		Consumer sender = mock(Consumer.class);
		double amount = 100.0;
		Transfer newTransfer = new Transfer(sender, Type.DEPOSIT, LocalDateTime.now(), amount);
		List<Transfer> transfers = new ArrayList<>();

		transfers.add(newTransfer);

		when(companyAccountRepository.findBySender(any())).thenReturn(transfers);
		companyAccountService.withdrawal(sender, amount, LocalDateTime.now());
		verify(companyAccountRepository).save(any());
	}

	@Test
	public void testDepositWithoutTime(){
		Consumer sender = mock(Consumer.class);
		double amount = 100.0;

		companyAccountService.deposit(sender,amount);

		verify(companyAccountRepository).save(any());
	}

	@Test
	public void testDepositWithTime(){
		Consumer sender = mock(Consumer.class);
		double amount = 100.0;

		companyAccountService.deposit(sender,amount, LocalDateTime.now());

		verify(companyAccountRepository).save(any());
	}

	@Test
	public void testPay(){
		Consumer sender = mock(Consumer.class);
		double amount = 100.0;
		Transfer newTransfer = new Transfer(sender, Type.DEPOSIT, LocalDateTime.now(), amount);
		List<Transfer> transfers = new ArrayList<>();

		transfers.add(newTransfer);

		when(companyAccountRepository.findBySender(any())).thenReturn(transfers);
		companyAccountService.pay(sender,amount);

		verify(companyAccountRepository).save(any());
	}

	@Test
	public void testPayout(){
		Consumer sender = mock(Consumer.class);
		double amount = 100.0;
		Transfer newTransfer = new Transfer(sender, Type.DEPOSIT, LocalDateTime.now(), amount);
		List<Transfer> transfers = new ArrayList<>();

		transfers.add(newTransfer);

		when(companyAccountRepository.findBySender(any())).thenReturn(transfers);
		companyAccountService.payOut(sender,amount);

		verify(companyAccountRepository).save(any());
	}


}
