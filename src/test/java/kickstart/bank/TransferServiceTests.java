package kickstart.bank;

import kickstart.bank.data.Transfer;
import kickstart.bank.data.Type;
import kickstart.bank.repository.CompanyAccountRepository;
import kickstart.bank.service.CompanyAccountService;
import kickstart.bank.service.TransferService;
import kickstart.bet.Bet;
import kickstart.bet.UBet;
import kickstart.user.data.CBGToBet;
import kickstart.user.data.Consumer;
import kickstart.user.data.Customer;
import kickstart.user.data.CustomerToBettingGroup;
import kickstart.user.repository.CBGToBetRepository;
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
	@Mock
	private CompanyAccountRepository companyAccountRepository;
	@InjectMocks
	private TransferService transferService;
	@Mock
	private Model model;
	@Mock
	private UBet uBet;
	@Mock
	private Bet bet;
	@Mock
	private Customer customer;
	@Mock
	private CustomerToBettingGroup customerToBettingGroup;
	@Mock
	private CBGToBet cbgToBets;
	@Mock
	private CBGToBetRepository cBGToBetRepository;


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

//	@Test
//	public void payOutBettingGroups_ShouldSaveTransfer_WhenWinIsNonZero() {
//		when(cbgToBets.getUBet()).thenReturn(uBet);
//		when(cbgToBets.getLeverage()).thenReturn((int) 2.0);
//		when(uBet.getWin()).thenReturn(50.0);  // Non-zero win
//		when(customerToBettingGroup.getCustomer()).thenReturn(customer);
//		when(cbgToBets.getCustomerToBettingGroup()).thenReturn(customerToBettingGroup);
////		when(uBet.getOriginal()).thenReturn(bet);
////		when(bet.getPrice()).thenReturn(100.0);
//
//		// Mock the repository to return the list
//		when(cBGToBetRepository.findAll()).thenReturn(List.of(cbgToBets));
//		transferService.payOutBettingGroups();
//		double expectedAmount = Math.floor(50.0 * 100 * 2.0) / 100.0;  // Expected amount calculation
//		verify(companyAccountRepository).save(argThat(transfer ->
//				transfer.getAmount() == expectedAmount &&
//						transfer.getType() == Type.BETTING_GROUP &&
//						transfer.getSender() == customer
//		));
//	}
}

