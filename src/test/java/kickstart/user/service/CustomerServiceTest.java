package kickstart.user.service;

import kickstart.user.data.BettingGroup;
import kickstart.user.data.Customer;
import kickstart.user.data.CustomerToBettingGroup;
import kickstart.user.repository.BettingGroupRepository;
import kickstart.user.repository.CustomerRepository;
import kickstart.user.repository.CustomerToBettingGroupRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.mockito.MockitoAnnotations.openMocks;

@SpringBootTest
class CustomerServiceTest {

	@Mock
	private CustomerRepository customerRepository;

	@Mock
	private BettingGroupRepository bettingGroupRepository;

	@Mock
	private CustomerToBettingGroupRepository cbgRepository;

	@InjectMocks
	private CustomerService customerService;

	@Autowired
	private UserAccountManagement userAccountManagement;

	private Customer customer;
	private BettingGroup bettingGroup;

	@BeforeEach
	void setUp() {
		openMocks(this);
//		customer = new Customer(userAccountManagement.create("a", Password.UnencryptedPassword.of("a"), "a", Role.of("CUSTOMER")));
		bettingGroup = new BettingGroup();
	}

	@Test
	void testAddBettingGroup() {
		Long bettingGroupId = 1L;
		CustomerToBettingGroup cbg = new CustomerToBettingGroup(customer, bettingGroup);

		UserAccount userAccount = userAccountManagement.findByUsername("a").get();

		when(customerRepository.findByUserAccount(userAccount)).thenReturn(customer);
		when(bettingGroupRepository.findById(bettingGroupId)).thenReturn(Optional.of(bettingGroup));
		when(cbgRepository.save(any(CustomerToBettingGroup.class))).thenReturn(cbg);

		customerService.addBettingGroup(userAccount, bettingGroupId);

		verify(customerRepository).save(customer);
		verify(bettingGroupRepository).save(bettingGroup);
		verify(cbgRepository).save(any(CustomerToBettingGroup.class));

		Assertions.assertEquals(1, customer.getGroups().size());
		Assertions.assertEquals(1, bettingGroup.getMembers().size());

		customerService.removeBettingGroup(userAccount, bettingGroupId);

		verify(customerRepository).delete(customer);
		verify(bettingGroupRepository).delete(bettingGroup);
		verify(cbgRepository).delete(any(CustomerToBettingGroup.class));

		Assertions.assertEquals(0, customer.getGroups().size());
		Assertions.assertEquals(0, bettingGroup.getMembers().size());
	}

}