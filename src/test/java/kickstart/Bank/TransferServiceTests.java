package kickstart.Bank;

import kickstart.bank.CompanyAccountService;
import kickstart.bank.Transfer;
import kickstart.bank.TransferService;
import kickstart.bank.Type;
import kickstart.user.data.Consumer;
import kickstart.user.data.Customer;
import kickstart.user.repository.CustomerRepository;
import kickstart.user.service.ConsumerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class TransferServiceTests {
	@Mock
	private ConsumerService consumerService;
	@Mock
	private CompanyAccountService companyAccountService;
	@InjectMocks
	private TransferService transferService;
	@Mock
	private Model model;


	@BeforeEach
	protected void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	public void withdrawalNegativeAmount(){
		String userName = "a";
		Consumer sender = mock(Consumer.class);

		when(consumerService.getConsumer(userName)).thenReturn(sender);
		when(companyAccountService.balanceOfSender(sender)).thenReturn(100.0);

		String negativeResult = transferService.processWithdrawal(-50, userName, model);
		assertEquals("error", negativeResult);
	}

	@Test
	public void withdrawalExceedsBalance(){
		String userName = "a";
		Consumer sender = mock(Consumer.class);

		when(companyAccountService.balanceOfSender(sender)).thenReturn(100.0);

		String exceedingBalanceAmount = transferService.processWithdrawal(150, userName, model);
		assertEquals("error", exceedingBalanceAmount);
	}

	@Test
	public void processWithdrawal() {
		String userName = "a";
		Consumer sender = mock(Customer.class);
		Model model = mock(Model.class);
		when(companyAccountService.balanceOfSender(sender)).thenReturn(100.0);
		when(consumerService.getConsumer(userName)).thenReturn(sender);

		String withdrawSuccess = transferService.processWithdrawal(30, userName, model);

		assertEquals("success", withdrawSuccess);
	}

	@Test
	public void depositNegativeAmount(){
		String userName = "a";
		Consumer sender = mock(Consumer.class);

		when(companyAccountService.balanceOfSender(sender)).thenReturn(100.0);

		String negativeResult = transferService.processDeposit(-50, model, userName);
		assertEquals("error", negativeResult);
	}

	@Test
	public void processDeposit() {
		String userName = "a";
		Consumer sender = mock(Consumer.class);

		when(consumerService.getConsumer(userName)).thenReturn(sender);
		when(companyAccountService.balanceOfSender(sender)).thenReturn(100.0);

		String deposit = transferService.processDeposit(30, model, userName);
		assertEquals("redirect:/customerTransfer", deposit);
	}


	@Test
	public void transferPage(){
		String userName = "a";
		Consumer sender = mock(Consumer.class);
		when(companyAccountService.balanceOfSender(sender)).thenReturn(4150.50);
		when(consumerService.getConsumer(userName)).thenReturn(sender);
		transferService.transferHistoryTable(model, userName);
	}

	@Test
	public void transferHistoryTable() {
		String userName = "a";
		Consumer sender = mock(Consumer.class);
		List<Transfer> transfers = new ArrayList<>();
		Transfer transfer1 = new Transfer(sender, Type.WITHDRAWAL, LocalDateTime.of(2023, 12, 4, 10, 0), -50);
		Transfer transfer2 = new Transfer(sender, Type.DEPOSIT, LocalDateTime.of(2023, 12, 4, 10, 0), 100);
		transfers.add(transfer1);
		transfers.add(transfer2);

		when(companyAccountService.findAll()).thenReturn(transfers);
		when(consumerService.getConsumer(userName)).thenReturn(sender);
		transferService.transferHistoryTable(model, userName);
		assertEquals(Type.WITHDRAWAL, transfers.get(0).getType());
		assertEquals(Type.DEPOSIT, transfers.get(1).getType());
	}


	@Test
	public void emptyTransferHistoryTable() {
		String userName = "a";
		Consumer sender = mock(Consumer.class);

		when(consumerService.getConsumer(userName)).thenReturn(sender);
		when(companyAccountService.findBySender(sender)).thenReturn(null);

		transferService.transferHistoryTable(model, userName);

		verify(model).addAttribute(eq("transferArray"), eq(new ArrayList<>()));

	}


}

