package kickstart.Managment.Worker;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.ui.Model;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.salespointframework.useraccount.UserAccountManagement;

import kickstart.bank.CompanyAccountRepository;
import kickstart.bank.CompanyAccountService;
import kickstart.bank.TransferService;
import org.salespointframework.useraccount.UserAccount;
import static org.mockito.Mockito.mock;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.anyDouble;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.anyString;

import java.util.Optional;
import kickstart.user.repository.CustomerRepository;
import kickstart.user.data.Customer;

class WorkerControllerTest {

    @Mock
    private Model model;

    @Mock
    private UserAccountManagement userAccountManagement;

    @Mock
    private TransferService transferService;

    @Mock
    private CustomerRepository customerRepository; // Мок для CustomerRepository

    @Mock
    private CompanyAccountService companyAccountService;

    @Mock
    private CompanyAccountRepository companyAccountRepository;

    @InjectMocks
    private WorkerController workerController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(workerController).build();
    }

    @Test
    void testGetWorkerMenu() throws Exception {
        // Мокаем UserAccount
        UserAccount mockUserAccount = mock(UserAccount.class);

        // Мокаем CustomerRepository
        when(customerRepository.findByUserAccount(any(UserAccount.class)))
            .thenReturn(mock(Customer.class));

        // Настраиваем мок для userAccountManagement
        when(userAccountManagement.findByUsername("john_doe")).thenReturn(Optional.of(mockUserAccount));

        // Мокаем CompanyAccountService
        when(companyAccountService.balanceOfSender(any())).thenReturn(1000.0); // Пример баланса

        // Выполняем запрос и проверяем результаты
        mockMvc.perform(MockMvcRequestBuilders.get("/worker?username=john_doe"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("worker_menu"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("customerInfo"));
    }


    @Test
    void testUploadMoney() throws Exception {
        // Мокаем метод transferService
        when(transferService.processDeposit(anyDouble(), eq(model), anyString())).thenReturn("success"); // Возвращаем строку
        mockMvc.perform(MockMvcRequestBuilders.post("/worker/uploadMoney")
                .param("value", "100")
                .param("username", "john_doe"))
                .andExpect(MockMvcResultMatchers.status().is3xxRedirection())
                .andExpect(MockMvcResultMatchers.redirectedUrl("/worker?username=john_doe"));
    }

    @Test
    void testRemoveMoney() throws Exception {
        // Мокаем метод transferService
        when(transferService.processWithdrawal(anyDouble(), anyString(), eq(model))).thenReturn("success");
        mockMvc.perform(MockMvcRequestBuilders.post("/worker/removeMoney")
                .param("value", "50")
                .param("username", "john_doe"))
                .andExpect(MockMvcResultMatchers.status().is3xxRedirection())
                .andExpect(MockMvcResultMatchers.redirectedUrl("/worker?username=john_doe"));
    }

    @Test
    void testReloadBalance() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/worker/reloadBalance")
                .param("username", "john_doe"))
                .andExpect(MockMvcResultMatchers.status().is3xxRedirection())
                .andExpect(MockMvcResultMatchers.redirectedUrl("/worker?username=john_doe"));
    }
}
