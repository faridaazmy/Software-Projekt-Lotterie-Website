package kickstart.user.data;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;



public class UserFormTest {

    @Test
    public void testUserFormConstructor() {
        UserForm userForm = new UserForm("Max Elias", "Max123", "Max.Elias@gmail.com", Role.CUSTOMER);
        assertEquals("Max Elias", userForm.getName());
        assertEquals("Max123", userForm.getPassword());
        assertEquals("Max.Elias@gmail.com", userForm.getEmail());
        assertEquals(Role.CUSTOMER, userForm.getRole());
    }

    @Test
    public void testSetName() {
        UserForm userForm = new UserForm();
        userForm.setName("Max Elias");
        assertEquals("Max Elias", userForm.getName());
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
        userForm.setEmail("Max.Elias@gmail.com");
        assertEquals("Max.Elias@gmail.com", userForm.getEmail());
    }

    @Test
    public void testSetRole() {
        UserForm userForm = new UserForm();
        userForm.setRole(Role.ADMIN);
        assertEquals(Role.ADMIN, userForm.getRole());
    }
}