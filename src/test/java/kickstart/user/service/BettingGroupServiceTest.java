package kickstart.user.service;

import kickstart.user.data.BettingGroup;
import kickstart.user.data.Customer;
import kickstart.user.repository.BettingGroupRepository;
import kickstart.user.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import java.util.Optional;
import static org.mockito.Mockito.*;


public class BettingGroupServiceTest {

	@Mock
	private BettingGroupRepository bettingGroupRepository;

	@Mock
	private CustomerRepository customerRepository;

	@Mock
	private UserAccountManagement userAccountManagement;

	@InjectMocks
	private BettingGroupService bettingGroupService;

	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	public void testRemoveMembers() {
		String bettingGroupEmail = "test@example.com";
		UserAccount userAccount = mock(UserAccount.class);
		BettingGroup bettingGroup = mock(BettingGroup.class);
		Customer customer = mock(Customer.class);

		when(bettingGroupRepository.save(any(BettingGroup.class))).thenReturn(bettingGroup);
		when(userAccountManagement.findByUsername(bettingGroupEmail)).thenReturn(Optional.of(userAccount));
		when(bettingGroupRepository.findByUserAccount(userAccount)).thenReturn(bettingGroup);
		when(customerRepository.findByUserAccount(userAccount)).thenReturn(customer);

		bettingGroupService.removeMembers(bettingGroupEmail, userAccount);

		verify(bettingGroup).removeMember(customer);
		verify(bettingGroupRepository).save(bettingGroup);
	}
/*
	@Test
	public void testCreateBettingGroup() {
		UserAccount userAccount = mock(UserAccount.class);
		BettingGroup bettingGroup = new BettingGroup(userAccount);

		when(bettingGroupRepository.save(any(BettingGroup.class))).thenReturn(bettingGroup);

		BettingGroup createdBettingGroup = bettingGroupService.createBettingGroup(userAccount);

		verify(bettingGroupRepository).save(bettingGroup);
		assert createdBettingGroup.equals(bettingGroup);
	}
*/
	@Test
	public void testFindAll() {
		bettingGroupService.findAll();
		verify(bettingGroupRepository).findAll();
	}
	//TODO
	/*
	@Test
	public void testWarnMember() {
		String name = "testGroup";
		Long id = 1L;
		UserAccount userAccount = mock(UserAccount.class);
		BettingGroup bettingGroup = mock(BettingGroup.class);
		Customer customer = mock(Customer.class);

		when(bettingGroupRepository.save(any(BettingGroup.class))).thenReturn(bettingGroup);
		when(userAccountManagement.findByUsername(name)).thenReturn(Optional.of(userAccount));
		when(bettingGroupRepository.findByUserAccount(userAccount)).thenReturn(bettingGroup);
		when(customerRepository.findById(id)).thenReturn(Optional.of(customer));

		bettingGroupService.warnMember(name, id);

		verify(bettingGroup).warnMember(customer);
		verify(bettingGroupRepository).save(bettingGroup);
	}*/

	@Test
	public void testKickMember() {
		String name = "testGroup";
		Long id = 1L;
		UserAccount userAccount = mock(UserAccount.class);
		BettingGroup bettingGroup = mock(BettingGroup.class);
		Customer customer = mock(Customer.class);

		when(bettingGroupRepository.save(any(BettingGroup.class))).thenReturn(bettingGroup);
		when(userAccountManagement.findByUsername(name)).thenReturn(Optional.of(userAccount));
		when(bettingGroupRepository.findByUserAccount(userAccount)).thenReturn(bettingGroup);
		when(customerRepository.findById(id)).thenReturn(Optional.of(customer));

		bettingGroupService.kickMember(name, id);

		verify(bettingGroup).removeMember(customer);
		verify(bettingGroupRepository).save(bettingGroup);
	}
}
