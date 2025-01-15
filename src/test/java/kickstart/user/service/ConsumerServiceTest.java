package kickstart.user.service;

import kickstart.bank.service.CompanyAccountService;
import kickstart.user.data.BettingGroup;
import kickstart.user.data.Consumer;
import kickstart.user.data.Customer;
import kickstart.user.repository.BettingGroupRepository;
import kickstart.user.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.salespointframework.useraccount.Role;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.data.util.Streamable;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class ConsumerServiceTest {

	@Mock
	private BettingGroupRepository bettingGroupRepository;

	@Mock
	private CustomerRepository customerRepository;

	@Mock
	private UserAccountManagement userAccountManagement;

	@Mock
	private CompanyAccountService companyAccountService;

	@InjectMocks
	private ConsumerService consumerService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void getConsumerTest_BettingGroup() {
		String username = "bettingGroupUser";
		UserAccount userAccount = mock(UserAccount.class);
		BettingGroup bettingGroup = mock(BettingGroup.class);

		when(userAccountManagement.findByUsername(username)).thenReturn(Optional.of(userAccount));
		when(userAccount.getRoles()).thenReturn(Streamable.of(Role.of("ROLE_BETTING_GROUP")));
		when(bettingGroupRepository.findByUserAccount(userAccount)).thenReturn(bettingGroup);

		// Mock der Balance für BettingGroup
		when(companyAccountService.balanceOfSender(bettingGroup)).thenReturn(0.0);

		Consumer result = consumerService.getConsumer(username);

		verify(bettingGroupRepository).findByUserAccount(userAccount);
		verify(companyAccountService).balanceOfSender(bettingGroup);
		assertEquals(bettingGroup, result);
		assertEquals(0.0, result.getBalance());
	}

	@Test
	void getConsumerTest_Customer() {
		String username = "customerUser";
		UserAccount userAccount = mock(UserAccount.class);
		Customer customer = mock(Customer.class);

		when(userAccountManagement.findByUsername(username)).thenReturn(Optional.of(userAccount));
		when(userAccount.getRoles()).thenReturn(Streamable.of(Role.of("ROLE_CUSTOMER")));
		when(customerRepository.findByUserAccount(userAccount)).thenReturn(customer);

		// Mock der Balance für Customer
		when(companyAccountService.balanceOfSender(customer)).thenReturn(0.0);

		Consumer result = consumerService.getConsumer(username);

		verify(customerRepository).findByUserAccount(userAccount);
		verify(companyAccountService).balanceOfSender(customer);
		assertEquals(customer, result);
		assertEquals(0.0, result.getBalance());
	}

	@Test
	void saveConsumerTest_BettingGroup() {
		BettingGroup bettingGroup = mock(BettingGroup.class);
		UserAccount userAccount = mock(UserAccount.class);

		when(bettingGroup.getUserAccount()).thenReturn(userAccount);
		when(userAccount.getRoles()).thenReturn(Streamable.of(Role.of("ROLE_BETTING_GROUP")));
		when(bettingGroupRepository.save(bettingGroup)).thenReturn(bettingGroup);

		Consumer result = consumerService.saveConsumer(bettingGroup);

		verify(bettingGroupRepository).save(bettingGroup);
		assertEquals(bettingGroup, result);
	}

	@Test
	void saveConsumerTest_Customer() {
		Customer customer = mock(Customer.class);
		UserAccount userAccount = mock(UserAccount.class);

		when(customer.getUserAccount()).thenReturn(userAccount);
		when(userAccount.getRoles()).thenReturn(Streamable.of(Role.of("ROLE_CUSTOMER")));
		when(customerRepository.save(customer)).thenReturn(customer);

		Consumer result = consumerService.saveConsumer(customer);

		verify(customerRepository).save(customer);
		assertEquals(customer, result);
	}
}

