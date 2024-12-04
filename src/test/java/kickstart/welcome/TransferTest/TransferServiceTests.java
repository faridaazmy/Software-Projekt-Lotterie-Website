package kickstart.welcome.TransferTest;

import kickstart.bank.CompanyAccountService;
import kickstart.bank.Transfer;
import kickstart.bank.TransferService;
import kickstart.user.data.Consumer;
import kickstart.user.data.Customer;
import kickstart.user.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.ui.Model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class TransferServiceTests {
	private CustomerRepository customerRepository;
	private CompanyAccountService companyAccountService;
	private TransferService transferService;
	private Model model;


	@BeforeEach
	protected void setUp() {
		customerRepository = mock(CustomerRepository.class);
		companyAccountService = mock(CompanyAccountService.class);
		transferService = new TransferService(customerRepository, companyAccountService);
	}

	@Test
	public void withdrawalNegativeAmount(){
		Customer customer = mock(Customer.class);
		Model model = mock(Model.class);
		when(companyAccountService.balanceOfSender(customer)).thenReturn(100.0);

		String negativeResult = transferService.processWithdrawal(-50, customer, model);
		assertEquals("error", negativeResult);
	}

	@Test
	public void withdrawalExceedsBalance(){
		Customer customer = mock(Customer.class);
		//Consumer sender = mock(Customer.class);
		Model model = mock(Model.class);
		when(companyAccountService.balanceOfSender(customer)).thenReturn(100.0);

		String exceedingBalanceAmount = transferService.processWithdrawal(150, customer, model);
		assertEquals("error", exceedingBalanceAmount);
	}

	@Test
	public void processWithdrawal() {
		//Consumer sender = mock(Customer.class);
		Customer customer = mock(Customer.class);
		Model model = mock(Model.class);
		when(companyAccountService.balanceOfSender(customer)).thenReturn(100.0);

		String withdrawSuccess = transferService.processWithdrawal(30, customer, model);

		assertEquals("success", withdrawSuccess);
	}

	@Test
	public void depositNegativeAmount(){
		Consumer sender = mock(Customer.class);
		Customer customer = mock(Customer.class);
		Model model = mock(Model.class);
		when(companyAccountService.balanceOfSender(sender)).thenReturn(100.0);

		String negativeResult = transferService.processDeposit(-50, customer, model);
		assertEquals("error", negativeResult);
	}

	@Test
	public void processDeposit() {
		Customer customer = mock(Customer.class);
		Model model = mock(Model.class);
		when(companyAccountService.balanceOfSender(customer)).thenReturn(100.0);

		String deposit = transferService.processDeposit(30, customer, model);
		assertEquals("redirect:/customerTransfer", deposit);
	}

	@Test
	public void transferPage(){
		Consumer sender = mock(Consumer.class);
		Model model = mock(Model.class);
		when(companyAccountService.balanceOfSender(sender)).thenReturn(4150.50);

		transferService.transferHistoryTable(model);
	}

	@Test
	public void transferHistoryTable() {
		Model model = mock(Model.class);
		List<Transfer> transfers = new ArrayList<>();
		Transfer transfer1 = new Transfer(null, "Withdrawal", LocalDateTime.of(2023, 12, 4, 10, 0), -50);
		Transfer transfer2 = new Transfer(null, "Deposit", LocalDateTime.of(2023, 12, 4, 10, 0), 100);
		transfers.add(transfer1);
		transfers.add(transfer2);

		when(companyAccountService.findAll()).thenReturn(transfers);

		transferService.transferHistoryTable(model);
		assertEquals("Deposit", transfers.get(0).getDetails());
		assertEquals("Withdrawal", transfers.get(1).getDetails());
	}


}


