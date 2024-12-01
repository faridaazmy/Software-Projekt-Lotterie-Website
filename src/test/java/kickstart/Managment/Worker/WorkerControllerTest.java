package kickstart.Managment.Worker;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.ui.Model;

import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

class WorkerControllerTest {

    @Mock
    private Model model;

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
        mockMvc.perform(MockMvcRequestBuilders.get("/worker?username=john_doe"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("worker_menu"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("customer"));
    }

    @Test
    void testFindCustomer() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/worker/findCustomer")
                .param("username", "john_doe"))
                .andExpect(MockMvcResultMatchers.status().is3xxRedirection())
                .andExpect(MockMvcResultMatchers.redirectedUrl("/worker?username=john_doe"));
    }

    @Test
    void testUploadMoney() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/worker/uploadMoney")
                .param("value", "100")
                .param("username", "john_doe"))
                .andExpect(MockMvcResultMatchers.status().is3xxRedirection())
                .andExpect(MockMvcResultMatchers.redirectedUrl("/worker?username=john_doe"));
    }

    @Test
    void testRemoveMoney() throws Exception {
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
