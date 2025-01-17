package kickstart.user.service;

import kickstart.user.data.BettingGroup;
import kickstart.user.data.Customer;
import kickstart.user.data.CustomerToBettingGroup;
import kickstart.user.repository.BettingGroupRepository;
import kickstart.user.repository.CustomerRepository;
import kickstart.user.repository.CustomerToBettingGroupRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
//import static org.mockito.MockitoAnnotations.openMocks;


public class CustomerServiceTest {
	@Mock
	private CustomerRepository customerRepository;

	@Mock
	private BettingGroupRepository bettingGroupRepository;

	@Mock
	private UserAccountManagement userAccountManagement;

	@Mock
	private CustomerToBettingGroupRepository cbgRepository;


	@InjectMocks
	private CustomerService customerService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testAddBettingGroup() {
		UserAccount userAccount = mock(UserAccount.class);
		Long bettingGroupId = 1L;
		Customer customer = mock(Customer.class);
		BettingGroup bettingGroup = mock(BettingGroup.class);

		when(customerRepository.findByUserAccount(userAccount)).thenReturn(customer);
		when(bettingGroupRepository.findById(bettingGroupId)).thenReturn(Optional.of(bettingGroup));
		when(cbgRepository.save(any(CustomerToBettingGroup.class))).thenAnswer(invocation -> invocation.getArgument(0));

		customerService.addBettingGroup(userAccount, bettingGroupId);

		verify(customer).addBettingGroup(any(CustomerToBettingGroup.class));
		verify(bettingGroup).addMember(any(CustomerToBettingGroup.class));
		verify(customerRepository).save(customer);
		verify(bettingGroupRepository).save(bettingGroup);
	}

	@Test
	void testRemoveBettingGroup() {
		// Mock dependencies
		UserAccount userAccount = mock(UserAccount.class);
		Long bettingGroupId = 1L;
		Customer customer = mock(Customer.class);
		BettingGroup bettingGroup = mock(BettingGroup.class);
		CustomerToBettingGroup cbg = mock(CustomerToBettingGroup.class);

		// Mock repository behaviors
		when(customerRepository.findByUserAccount(userAccount)).thenReturn(customer);
		when(bettingGroupRepository.findById(bettingGroupId)).thenReturn(Optional.of(bettingGroup));
		when(cbgRepository.save(any(CustomerToBettingGroup.class))).thenReturn(cbg);

		// Execute the method under test
		customerService.removeBettingGroup(userAccount, bettingGroupId);

		// Verify interactions
		verify(customer).removeBettingGroup(cbg);
		verify(customerRepository).save(customer);
	}



	@Test
	void testCreateCustomer() {
		UserAccount userAccount = mock(UserAccount.class);
		Customer customer = new Customer(userAccount);

		when(customerRepository.save(any(Customer.class))).thenReturn(customer);

		Customer result = customerService.createCustomer(userAccount);

		assertEquals(customer, result);
		verify(customerRepository).save(any(Customer.class));
	}

	@Test
	void testFindByUsername() {
		String customerUsername = "a";
		UserAccount userAccount = mock(UserAccount.class);
		Customer customer = mock(Customer.class);

		when(userAccountManagement.findByUsername(customerUsername)).thenReturn(Optional.of(userAccount));
		when(customerRepository.findByUserAccount(userAccount)).thenReturn(customer);

		Customer result = customerService.findByUsername(customerUsername);

		assertEquals(customer, result);
	}
}


