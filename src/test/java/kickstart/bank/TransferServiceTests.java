package kickstart.bank;

import kickstart.bank.data.Transfer;
import kickstart.bank.data.Type;
import kickstart.bank.repository.CompanyAccountRepository;
import kickstart.bank.service.CompanyAccountService;
import kickstart.bank.service.TransferService;
import kickstart.bet.Bet;
import kickstart.bet.UBet;
//import kickstart.bet.ULotto;
import kickstart.user.data.*;
import kickstart.user.repository.CBGToBetRepository;
import kickstart.user.service.ConsumerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;

import javax.money.Monetary;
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
	private CBGToBet cbgToBet;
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
		transferService.TransferPage(sender, model);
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

	@Test
	void testPayOutBettingGroups() {
		List<CBGToBet> cbgToBets = new ArrayList<>();
		cbgToBets.add(cbgToBet);

		when(cBGToBetRepository.findAll()).thenReturn(cbgToBets);
		when(cbgToBet.getCustomerToBettingGroup()).thenReturn(customerToBettingGroup);
		when(customerToBettingGroup.getCustomer()).thenReturn(customer);
		when(cbgToBet.getLeverage()).thenReturn(1);
		when(cbgToBet.getUBet()).thenReturn(uBet);
		when(uBet.getWin()).thenReturn(100.0);
		when(uBet.getOriginal()).thenReturn(bet);
		when(bet.getPrice()).thenReturn(Monetary.getDefaultAmountFactory().setCurrency("EUR").setNumber(50).create());

		transferService.payOutBettingGroups();

		verify(companyAccountService, times(1)).save(any(Transfer.class));
	}

//	@Test
//	void testPayOutLottoGroup() {
//		List<ULotto> uLottos = new ArrayList<>();
//		ULotto uLotto = mock(ULotto.class);
//		BettingGroup bettingGroup = mock(BettingGroup.class);
//		Consumer consumer = mock(Consumer.class);
//		uLottos.add(uLotto);
//
//		when(uLottoRepo.findAll()).thenReturn(uLottos);
//		when(uLotto.getConsumer()).thenReturn(bettingGroup);
//		when(bettingGroup.getMembers()).thenReturn(List.of(mock(CustomerToBettingGroup.class)));
//		when(bettingGroup.getMembers().get(0).getCustomer()).thenReturn(consumer);
//		when(uLotto.getOriginal()).thenReturn(bet);
//		when(uLotto.getOriginal().isActive()).thenReturn(true);
//		when(bet.getPrice()).thenReturn(Monetary.getDefaultAmountFactory().setCurrency("EUR").setNumber(50).create());
//		when(uLotto.getWin()).thenReturn(200.0);
//		when(companyAccountService.balanceOfSender(consumer)).thenReturn(100.0);
//
//		transferService.payOutLottoGroup();
//
//		// Verify that multiple transfers were saved
//		verify(companyAccountService, atLeastOnce()).save(any(Transfer.class));
//	}
}

