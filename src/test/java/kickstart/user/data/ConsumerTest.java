package kickstart.user.data;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.salespointframework.useraccount.UserAccount;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;


public class ConsumerTest {

    private Consumer consumer;
    private UserAccount userAccount;

    @BeforeEach
    public void setUp() {
        userAccount = mock(UserAccount.class);
        consumer = new Consumer(userAccount) {};
    }

    @Test
    public void testDeposit() {
        consumer.deposit(100.0);
        assertEquals(100.0, consumer.getBalance());
    }

    @Test
    public void testWithdraw() {
        consumer.deposit(100.0);
        consumer.withdraw(50.0);
        assertEquals(50.0, consumer.getBalance());
    }

    @Test
    public void testWithdrawMoreThanBalance() {
        consumer.deposit(100.0);
        consumer.withdraw(150.0);
        assertEquals(-50.0, consumer.getBalance());
    }

    @Test
    public void testSetUserAccount() {
        UserAccount newUserAccount = mock(UserAccount.class);
        consumer.setUserAccount(newUserAccount);
        assertEquals(newUserAccount, consumer.getUserAccount());
    }
}