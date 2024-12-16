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
import org.salespointframework.useraccount.Role;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.salespointframework.useraccount.Password.UnencryptedPassword;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.Arrays;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.MockitoAnnotations.openMocks;

@SpringBootTest
class CustomerServiceTest {

	MockMvc mockMvc;

	@Autowired
	private WebApplicationContext webApplicationContext;

	@Mock
	private CustomerRepository customerRepository;

	@Mock
	private BettingGroupRepository bettingGroupRepository;

	@Mock
	private CustomerToBettingGroupRepository cbgRepository;

	@InjectMocks
	private CustomerService customerService;

	@Mock
	private UserAccountManagement userAccountManagement;

	private UserAccount customerUserAccount;
	private Customer customer;
	private UserAccount groupUserAccount;
	private BettingGroup bettingGroup;

	private Long bettingGroupId = 1L;

	@BeforeEach
	void setUp() {
		this.mockMvc = MockMvcBuilders.webAppContextSetup(this.webApplicationContext).build();
		openMocks(this);

		bettingGroupId = 1L;

		customerUserAccount = userAccountManagement.create("username", UnencryptedPassword.of("password"), Role.of("CUSTOMER"));
		groupUserAccount = userAccountManagement.create("groupname", UnencryptedPassword.of("password"), Role.of("GROUP"));
		bettingGroup = new BettingGroup(groupUserAccount);
		customer = new Customer(customerUserAccount);

		when(bettingGroupRepository.findAll()).thenReturn(Collections.singletonList(bettingGroup).stream().map(i -> i).toList());
		when(customerRepository.findAll()).thenReturn(Collections.singletonList(customer).stream().map(i -> i).toList());

		when(customerRepository.findByUserAccount(customerUserAccount)).thenReturn(customer);
		when(bettingGroupRepository.findByUserAccount(customerUserAccount)).thenReturn(bettingGroup);
		when(cbgRepository.save(any(CustomerToBettingGroup.class))).thenReturn(new CustomerToBettingGroup(customer, bettingGroup));
		when(bettingGroupRepository.findById(bettingGroupId)).thenReturn(Optional.of(bettingGroup));

		// verify(bettingGroupRepository).findById(bettingGroupId);

	}

	/*@Test
	void testAddBettingGroup() {
		CustomerToBettingGroup cbg = new CustomerToBettingGroup(customer, bettingGroup);
		when(cbgRepository.save(any(CustomerToBettingGroup.class))).thenReturn(cbg);

		assertEquals(bettingGroupRepository.findById(bettingGroupId).get(), bettingGroup);

		customerService.addBettingGroup(customerUserAccount, bettingGroupId);



		verify(customerRepository).save(customer);
		verify(bettingGroupRepository).save(bettingGroup);
		verify(cbgRepository).save(any(CustomerToBettingGroup.class));;

		Assertions.assertEquals(1, customer.getGroups().size());
		Assertions.assertEquals(1, bettingGroup.getMembers().size());

		customerService.removeBettingGroup(customerUserAccount, bettingGroupId);

		verify(customerRepository).delete(customer);
		verify(bettingGroupRepository).delete(bettingGroup);
		verify(cbgRepository).delete(any(CustomerToBettingGroup.class));

		Assertions.assertEquals(0, customer.getGroups().size());
		Assertions.assertEquals(0, bettingGroup.getMembers().size());
	}*/

}


