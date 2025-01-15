package kickstart.Managment.Worker;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CustomerInfoTest {

    @Test
    void testCustomerInfoConstructor() {
        CustomerInfo customer = new CustomerInfo("john_doe", "john@mail.com", "100.0");

        assertEquals("john_doe", customer.getUsername());
        assertEquals("john@mail.com", customer.getEmail());
        assertEquals("100.0", customer.getBalance());
    }

    @Test
    void testSettersAndGetters() {
        CustomerInfo customer = new CustomerInfo();
        customer.setUsername("alice_smith");
        customer.setEmail("alice@mail.com");
        customer.setBalance("250.5");

        assertEquals("alice_smith", customer.getUsername());
        assertEquals("alice@mail.com", customer.getEmail());
        assertEquals("250.5", customer.getBalance());
    }
}
