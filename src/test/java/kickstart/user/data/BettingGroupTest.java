package kickstart.user.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.salespointframework.useraccount.UserAccount;

import java.util.Set;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class BettingGroupTest {

    @Mock
    private UserAccount userAccount;

    @Mock
    private Customer customer;

    @Mock
    private CustomerToBettingGroup customerToBettingGroup;

    private BettingGroup bettingGroup;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        bettingGroup = new BettingGroup(userAccount);
    }

    @Test
    public void testAddMember() {
        when(customerToBettingGroup.getCustomer()).thenReturn(customer);
        bettingGroup.addMember(customerToBettingGroup);
        Set<CustomerToBettingGroup> members = bettingGroup.getMembers();
        assertTrue(members.contains(customerToBettingGroup));
    }

    @Test
    public void testRemoveMember() {
        CustomerToBettingGroup customerToBettingGroup = new CustomerToBettingGroup(customer, bettingGroup);
        bettingGroup.addMember(customerToBettingGroup);
        bettingGroup.removeMember(customer);
        assertTrue(customerToBettingGroup.isWasKicked());
    }

    @Test
    public void testWarnMember() {
        when(customerToBettingGroup.getCustomer()).thenReturn(customer);
        bettingGroup.addMember(customerToBettingGroup);
        bettingGroup.warnMember(customer);
        verify(customerToBettingGroup, times(1)).warnMember();
    }

    @Test
    public void testDistributeMemberPassword() {
        bettingGroup.distributeMemberPassword();
    }

    @Test
    public void testGetMembersWhenEmpty() {
        Set<CustomerToBettingGroup> members = bettingGroup.getMembers();
        assertTrue(members.isEmpty());
    }

    @Test
    public void testGetMembersWhenNotEmpty() {
        when(customerToBettingGroup.getCustomer()).thenReturn(customer);
        bettingGroup.addMember(customerToBettingGroup);
        Set<CustomerToBettingGroup> members = bettingGroup.getMembers();
        assertFalse(members.isEmpty());
        assertTrue(members.contains(customerToBettingGroup));
    }

}




