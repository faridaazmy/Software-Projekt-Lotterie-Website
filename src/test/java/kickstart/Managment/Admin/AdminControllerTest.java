package kickstart.Managment.Admin;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;
import org.salespointframework.useraccount.UserAccount;

import kickstart.user.data.UserForm;
import kickstart.user.service.CustomerService;
import kickstart.user.service.UserService;
import kickstart.bank.TransferService;


public class AdminControllerTest {

    @Mock
    private UserService userService;

    @Mock
    private CustomerService customerService;

    @Mock
    private TransferService transferService;

    @Mock
    private Model model;

    @InjectMocks
    private AdminController adminController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAdminPanel() {
        // Act
        String viewName = adminController.getAdminPanel(model);

        // Assert
        verify(model).addAttribute(eq("lottoStats"), any(LottoStats.class));
        verify(model).addAttribute(eq("soccerStats"), any(SoccerStats.class));
        verify(model).addAttribute("title", "Admin Panel");
        assertThat(viewName).isEqualTo("admin_panel");
    }

    @Test
    void testInputWinningValues() {
        // Act
        String viewName = adminController.inputWinningValues(1, 2, 3, 4, 5, 6, model);

        // Assert
        assertThat(viewName).isEqualTo("redirect:/admin");
    }

    @Test
    void testGetAdminCreationPanel() {
        // Act
        String viewName = adminController.getAdminCreationPanel(model);

        // Assert
        verify(model).addAttribute("title", "Create new Admin");
        assertThat(viewName).isEqualTo("admin_create");
    }

    @Test
    void testCreateNewAdmin() {
        // Arrange
        String username = "admin";
        String password = "password";
        String email = "admin@example.com";

        // Создайте объект UserAccount, который будет передан в метод
        UserAccount userAccount = mock(UserAccount.class);

        // Настройте mock для userService (если необходимо)
        when(userService.createUser(any(UserForm.class))).thenReturn(userAccount);

        // Act
        String viewName = adminController.createNewAdmin(model, username, password, email);

        // Assert
        verify(userService).createUser(any(UserForm.class)); // Проверка вызова метода с UserForm
        verify(customerService).createCustomer(userAccount); // Проверка вызова с UserAccount
        assertThat(viewName).isEqualTo("redirect:/admin");
    }


    @Test
    void testGetTransferHistory() {
        // Arrange
        String username = "user123";

        // Act
        String viewName = adminController.getTransferHistory(model, username);

        // Assert
        verify(transferService).transferHistoryTable(model, username);
        assertThat(viewName).isEqualTo("admin_transfers");
    }
}
