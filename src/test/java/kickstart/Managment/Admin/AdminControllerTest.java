package kickstart.Managment.Admin;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;

import kickstart.user.data.UserForm;
import kickstart.user.service.CustomerService;
import kickstart.user.service.UserService;
import kickstart.bank.service.TransferService;
import kickstart.bet.UBetService;


public class AdminControllerTest {

    @Mock
    private UserService userService;

    @Mock
    private CustomerService customerService;

    @Mock
    private TransferService transferService;

    @Mock
    private Model model;

    @Mock
    private UBetService uBetService;

    @Mock
    private UserAccountManagement userAccountManagement;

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

        UserAccount userAccount = mock(UserAccount.class);

        when(userService.createUser(any(UserForm.class))).thenReturn(userAccount);

        // Act
        String viewName = adminController.createNewAdmin(model, username, password, email);

        // Assert
        verify(userService).createUser(any(UserForm.class)); 
        verify(customerService).createCustomer(userAccount); 
        assertThat(viewName).isEqualTo("redirect:/admin");
    }


    @Test
    void testGetTransferHistory() {
        // Подготовка
        String username = "user123";
        UserAccount mockUserAccount = mock(UserAccount.class); // Мокаем объект UserAccount

        // Мокаем поведение метода userAccountManagement.findByUsername
        when(userAccountManagement.findByUsername(username)).thenReturn(Optional.of(mockUserAccount));

        // Действия
        String viewName = adminController.getTransferHistory(model, username);

        // Проверка
        verify(transferService).transferHistoryTable(model, username); // Проверяем, что этот метод был вызван
        assertThat(viewName).isEqualTo("admin_transfers");
    }

}
