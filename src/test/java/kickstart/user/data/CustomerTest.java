package kickstart.user.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.salespointframework.useraccount.UserAccount;

import java.util.Set;

import static org.mockito.Mockito.*;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {

    @Mock
    private UserAccount userAccount;

    @Mock
    private BettingGroup bettingGroup;

    @Mock
    private CustomerToBettingGroup customerToBettingGroup;

    private Customer customer;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        customer = new Customer(userAccount);
    }

    @Test
    public void testAddBettingGroup() {
        when(customerToBettingGroup.getBettingGroup()).thenReturn(bettingGroup);


        customer.addBettingGroup(customerToBettingGroup);


        Set<CustomerToBettingGroup> groups = customer.getGroups();
        assertTrue(groups.contains(customerToBettingGroup), "Group should be added to the customer.");
    }

    @Test
    public void testRemoveBettingGroup() {

        when(customerToBettingGroup.getBettingGroup()).thenReturn(bettingGroup);
        customer.addBettingGroup(customerToBettingGroup); // Füge die Gruppe zuerst hinzu


        customer.removeBettingGroup(customerToBettingGroup);


        Set<CustomerToBettingGroup> groups = customer.getGroups();
        assertFalse(groups.contains(customerToBettingGroup), "Group should be removed from the customer.");
    }

    /*@Test
    public void testChangeGroupPortion() {
        // Arrange
        double initialPortion = 100.0;
        double newPortion = 150.0;

    }*/

    @Test
    public void testGetGroupsWhenEmpty() {
        Set<CustomerToBettingGroup> groups = customer.getGroups();
        assertTrue(groups.isEmpty(), "The groups set should be empty when no groups are added.");
    }

    @Test
    public void testGetGroupsWhenNotEmpty() {

        when(customerToBettingGroup.getBettingGroup()).thenReturn(bettingGroup);
        customer.addBettingGroup(customerToBettingGroup);


        Set<CustomerToBettingGroup> groups = customer.getGroups();
        assertFalse(groups.isEmpty(), "The groups set should not be empty after adding a group.");
        assertTrue(groups.contains(customerToBettingGroup), "The group should be in the customer's group set.");
    }
}
