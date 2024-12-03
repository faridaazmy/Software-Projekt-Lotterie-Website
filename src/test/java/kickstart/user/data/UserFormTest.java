package kickstart.user.data;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



public class UserFormTest {

    @Test
    public void testUserFormConstructor() {
        UserForm userForm = new UserForm("John Doe", "password123", "john.doe@example.com", Role.CUSTOMER);
        assertEquals("John Doe", userForm.getName());
        assertEquals("password123", userForm.getPassword());
        assertEquals("john.doe@example.com", userForm.getEmail());
        assertEquals(Role.CUSTOMER, userForm.getRole());
    }

    @Test
    public void testSetName() {
        UserForm userForm = new UserForm();
        userForm.setName("Jane Doe");
        assertEquals("Jane Doe", userForm.getName());
    }

    @Test
    public void testSetPassword() {
        UserForm userForm = new UserForm();
        userForm.setPassword("newpassword");
        assertEquals("newpassword", userForm.getPassword());
    }

    @Test
    public void testSetEmail() {
        UserForm userForm = new UserForm();
        userForm.setEmail("jane.doe@example.com");
        assertEquals("jane.doe@example.com", userForm.getEmail());
    }

    @Test
    public void testSetRole() {
        UserForm userForm = new UserForm();
        userForm.setRole(Role.ADMIN);
        assertEquals(Role.ADMIN, userForm.getRole());
    }
}