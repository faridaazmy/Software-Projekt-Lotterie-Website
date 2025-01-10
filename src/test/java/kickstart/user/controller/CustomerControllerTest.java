package kickstart.user.controller;

import kickstart.user.data.BettingGroup;
import kickstart.user.data.Customer;
import kickstart.user.data.CustomerToBettingGroup;
import kickstart.user.service.BettingGroupService;
import kickstart.user.service.ConsumerService;
import kickstart.user.service.CustomerService;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.salespointframework.useraccount.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;

import java.security.Principal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class CustomerControllerTest {

	@Mock
	private UserAccountManagement userAccountManagement;

	@Mock
	private BettingGroupService bettingGroupService;

	@Mock
	private CustomerService customerService;

	@Mock
	private ConsumerService consumerService;

	@Mock
	private Model model;

	@InjectMocks
	private CustomerController customerController;

	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this);

		org.springframework.security.core.userdetails.User userDetails = new org.springframework.security.core.userdetails.User(
			"testUser",
			"password",
			List.of()
		);

		var authentication = new UsernamePasswordAuthenticationToken(
			userDetails,
			null,
			List.of()
		);

		var securityContext = SecurityContextHolder.createEmptyContext();
		securityContext.setAuthentication(authentication);
		SecurityContextHolder.setContext(securityContext);
	}

	@AfterEach
	public void tearDown() {
		SecurityContextHolder.clearContext();
	}

	@Test
	void testJoinBettingGroup() {
		String groupId = "1";
		BettingGroup bettingGroup = new BettingGroup();
		UserAccount userAccount = mock(UserAccount.class);

		when(userAccountManagement.findByUsername("testUser")).thenReturn(Optional.of(userAccount));

		String result = customerController.joinBettingGroup(groupId, bettingGroup);

		verify(customerService).addBettingGroup(userAccount, Long.parseLong(groupId));
		assertEquals("redirect:/joinGroup", result);
	}

	@Test
	void testBettingGroupSelection() {
		List<BettingGroup> allGroups = new ArrayList<>();
		allGroups.add(new BettingGroup());
		when(bettingGroupService.findAll()).thenReturn(allGroups);

		Customer customer = mock(Customer.class);
		when(consumerService.getConsumer("testUser")).thenReturn(customer);
		when(customer.getGroups()).thenReturn(Set.of());

		String result = customerController.bettingGroupSelection(model);

		verify(model).addAttribute(eq("bettingGroups"), any());
		verify(model).addAttribute(eq("bettingGroup"), any(BettingGroup.class));
		assertEquals("joinGroup", result);
	}

	@Test
	void testLeaveBettingGroup() {
		String groupId = "187";
		BettingGroup bettingGroup = new BettingGroup();
		UserAccount userAccount = mock(UserAccount.class);

		when(userAccountManagement.findByUsername("testUser")).thenReturn(Optional.of(userAccount));

		String result = customerController.leaveBettingGroup(groupId, bettingGroup);

		verify(customerService).removeBettingGroup(userAccount, Long.parseLong(groupId));
		assertEquals("redirect:/leaveGroup", result);
	}

	@Test
	void testBettingGroupToRemoveSelection() {
		Customer customer = mock(Customer.class);
		CustomerToBettingGroup ctb = mock(CustomerToBettingGroup.class);
		Set<CustomerToBettingGroup> groups = Set.of(ctb);
		when(consumerService.getConsumer("testUser")).thenReturn(customer);
		when(customer.getGroups()).thenReturn(groups);

		BettingGroup bettingGroup = new BettingGroup();
		when(ctb.getBettingGroup()).thenReturn(bettingGroup);

//		String result = customerController.bettingGroupToRemoveSelection(model);
//
//		verify(model).addAttribute(eq("bettingGroups"), any());
//		verify(model).addAttribute(eq("bettingGroup"), any(BettingGroup.class));
//		verify(model).addAttribute(eq("details"), any());
//		assertEquals("leaveGroup", result);
	}

	@Test
	void testBettingGroupToRemoveSelectionNoGroups() {
		// Mocking a customer with no betting groups
		Customer customer = mock(Customer.class);
		when(consumerService.getConsumer("testUser")).thenReturn(customer);
		when(customer.getGroups()).thenReturn(Collections.emptySet()); // No betting groups

		// Mocking model to verify attributes
		String result = customerController.bettingGroupToRemoveSelection(mock(Principal.class), model);

		verify(model).addAttribute(eq("bettingGroups"), any());
		verify(model).addAttribute(eq("bettingGroup"), any(BettingGroup.class));
		verify(model).addAttribute(eq("details"), any());
		assertEquals("leaveGroup", result);
	}

	@Test
	void testBettingGroupSelectionNoGroups() {
		List<BettingGroup> allGroups = new ArrayList<>();
		when(bettingGroupService.findAll()).thenReturn(allGroups); // No betting groups available

		Customer customer = mock(Customer.class);
		when(consumerService.getConsumer("testUser")).thenReturn(customer);
		when(customer.getGroups()).thenReturn(Set.of());

		String result = customerController.bettingGroupSelection(model);

		verify(model).addAttribute(eq("bettingGroups"), any());
		verify(model).addAttribute(eq("bettingGroup"), any(BettingGroup.class));
		assertEquals("joinGroup", result);
	}

	@Test
	void testBettingGroupSelectionAlreadyInGroup() {
		BettingGroup bettingGroup = new BettingGroup();
		List<BettingGroup> allGroups = new ArrayList<>(List.of(bettingGroup));
		when(bettingGroupService.findAll()).thenReturn(allGroups);

		// Mocking customer and their groups
		Customer customer = mock(Customer.class);
		Set<CustomerToBettingGroup> groups = Set.of(mock(CustomerToBettingGroup.class)); // User already in a group
		when(consumerService.getConsumer("testUser")).thenReturn(customer);
		when(customer.getGroups()).thenReturn(groups);

		String result = customerController.bettingGroupSelection(model);

		verify(model).addAttribute(eq("bettingGroups"), any());
		assertEquals("joinGroup", result);
	}

	@Test
	void testBettingGroupToRemoveSelectionNoBettingGroups() {
		Customer customer = mock(Customer.class);
		when(consumerService.getConsumer("testUser")).thenReturn(customer);
		when(customer.getGroups()).thenReturn(Collections.emptySet()); // No groups

		String result = customerController.bettingGroupToRemoveSelection(mock(Principal.class), model);

		verify(model).addAttribute(eq("bettingGroups"), any());
		assertEquals("leaveGroup", result);
	}
}



