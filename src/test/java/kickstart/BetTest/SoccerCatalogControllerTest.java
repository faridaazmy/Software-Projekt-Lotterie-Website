package kickstart.BetTest;

import kickstart.bet.*;
import kickstart.bet.repository.BetRepository;
import kickstart.bet.controller.*;
import kickstart.bet.repository.USoccerBetRepo;
import kickstart.user.service.ConsumerService;
import kickstart.bank.CompanyAccountService;
import kickstart.user.service.BettingGroupService;
import kickstart.user.data.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.salespointframework.catalog.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.ui.Model;
import org.springframework.web.context.WebApplicationContext;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
class SoccerCatalogControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @Mock
    private BetRepository betRepository;

    @Mock
    private BetService betService;

    @Mock
    private USoccerBetRepo uSoccerBetRepo;

    @Mock
    private ConsumerService consumerService;

    @Mock
    private CompanyAccountService transferService;

    @Mock
    private BettingGroupService bettingGroupService;

    @InjectMocks
    private SoccerCatalogController soccerCatalogController;

    private SoccerBet soccerBet;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        this.mockMvc = MockMvcBuilders.webAppContextSetup(this.webApplicationContext).build();
        soccerBet = new SoccerBet();  // Mocking a SoccerBet object for testing
        when(betService.findSoccerBets()).thenReturn(Collections.singletonList(soccerBet));
    }

    @Test
    void testSoccerCatalog() throws Exception {
        mockMvc.perform(get("/soccer/all/"))
                .andExpect(status().isOk())
                .andExpect(view().name("soccerCatalog"))
                .andExpect(model().attributeExists("bets"))
                .andExpect(model().attributeExists("selectedDate"))
                .andExpect(model().attributeExists("lockBet"))
                .andExpect(model().attributeExists("time"));
    }

    @Test
    void testBundesligaCatalog() throws Exception {
        mockMvc.perform(get("/soccer/bundesliga/"))
                .andExpect(status().isOk())
                .andExpect(view().name("soccerCatalog"))
                .andExpect(model().attributeExists("bets"))
                .andExpect(model().attributeExists("selectedDate"))
                .andExpect(model().attributeExists("lockBet"))
                .andExpect(model().attributeExists("time"))
                .andExpect(model().attribute("title", "Bundesliga"));
    }

    @Test
    void testBundesliga2Catalog() throws Exception {
        mockMvc.perform(get("/soccer/bundesliga_2/"))
                .andExpect(status().isOk())
                .andExpect(view().name("soccerCatalog"))
                .andExpect(model().attributeExists("bets"))
                .andExpect(model().attributeExists("selectedDate"))
                .andExpect(model().attributeExists("lockBet"))
                .andExpect(model().attributeExists("time"))
                .andExpect(model().attribute("title", "2. Bundesliga"));
    }

/*     @Test
    void testBuyBet() throws Exception {
        // Create a mock of Product.ProductIdentifier
        Product.ProductIdentifier productId = mock(Product.ProductIdentifier.class);
        when(productId.toString()).thenReturn("123");
    
        // Mock the behavior of consumerService.getConsumer to return a mock Consumer for "testUser"
        Consumer mockConsumer = mock(Consumer.class);
        when(consumerService.getConsumer("testUser")).thenReturn(mockConsumer);
    
        // Perform the POST request
        mockMvc.perform(post("/soccer/bundesliga/bet/")
                                .param("id", productId.toString())
                                .param("buttonValue", "1")
                                .param("inputAmount", "100.0")
                                .principal(() -> "testUser")
                                .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().is3xxRedirection())
                .andExpect(header().string("Location", "/soccer/bundesliga/"));
    
        // Verify interactions
        verify(transferService, times(1)).withdrawal(any(), eq(100.0));
        verify(uSoccerBetRepo, times(1)).save(any());
    } */


    @Test
    void testHandleUnknownPath() throws Exception {
        mockMvc.perform(get("/soccer/unknown"))
                .andExpect(status().isOk())
                .andExpect(view().name("custom-error"))
                .andExpect(model().attributeExists("time"))
                .andExpect(model().attributeExists("title"));
    }
}
