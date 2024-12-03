package kickstart.user.controller;

import kickstart.user.data.Consumer;
import kickstart.user.data.Customer;
import kickstart.user.data.Role;
import kickstart.user.data.UserForm;
import kickstart.user.service.BettingGroupService;
import kickstart.user.service.ConsumerService;
import kickstart.user.service.CustomerService;
import kickstart.user.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import java.security.Principal;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


public class UserControllerTest {

    @Mock
    private UserService userService;

    @Mock
    private BettingGroupService bettingGroupService;

    @Mock
    private CustomerService customerService;

    @Mock
    private UserAccountManagement userAccountManagement;

    @Mock
    private ConsumerService consumerService;

    @Mock
    private Model model;

    @Mock
    private Errors errors;

    @InjectMocks
    private UserController userController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // @Test
    // public void testGetIndex() {
    //     SecurityContext securityContext = mock(SecurityContext.class);
    //     SecurityContextHolder.setContext(securityContext);
    //     Principal principal = mock(Principal.class);
    //     when(securityContext.getAuthentication().getPrincipal()).thenReturn(principal);
    //     when(principal.getName()).thenReturn("testUser");

    //     String result = userController.getIndex();
    //     assertEquals("welcome", result);
    // }

    @Test
    public void testLoginPage() {
        String result = userController.loginPage();
        assertEquals("login", result);
    }

    @Test
    public void testRegisterPage() {
        String result = userController.registerPage(model);
        verify(model, times(1)).addAttribute(eq("userForm"), any(UserForm.class));
        assertEquals("register", result);
    }

    @Test
    public void testRegister() {
        UserForm userForm = new UserForm();
        userForm.setRole(Role.CUSTOMER);

        when(userService.createUser(any(UserForm.class))).thenReturn(mock(UserAccount.class));
        when(customerService.createCustomer(any(UserAccount.class))).thenReturn(mock(Customer.class));

        String result = userController.register(userForm, errors);
        assertEquals("redirect:/login", result);
    }

    @Test
    public void testRegisterWithErrors() {
        UserForm userForm = new UserForm();
        userForm.setRole(Role.CUSTOMER);

        when(errors.hasErrors()).thenReturn(true);

        String result = userController.register(userForm, errors);
        assertEquals("register", result);
    }

    // @Test
    // public void testKontoPage() {
    //     SecurityContext securityContext = mock(SecurityContext.class);
    //     SecurityContextHolder.setContext(securityContext);
    //     when(securityContext.getAuthentication().getName()).thenReturn("testUser");

    //     when(consumerService.getConsumer("testUser")).thenReturn(mock(Consumer.class));

    //     String result = userController.kontoPage(model);
    //     verify(model, times(1)).addAttribute(eq("user"), any());
    //     assertEquals("kontoPage", result);
    // }

    @Test
    public void testGewinngemeinschaft() {
        String result = userController.gewinngemeinschaft();
        assertEquals("gewinngemeinschaft", result);
    }

    @Test
    public void testUpdateUser() {
        UserForm userForm = new UserForm();
        String result = userController.updateUser(userForm, errors);
        assertEquals("/", result);
    }
}
