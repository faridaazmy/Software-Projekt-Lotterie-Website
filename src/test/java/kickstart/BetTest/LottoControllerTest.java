package kickstart.BetTest;

import kickstart.bet.*;
import kickstart.bank.CompanyAccountService;
import kickstart.bet.repository.BetRepository;
import kickstart.user.service.ConsumerService;
import kickstart.user.data.Consumer;
import kickstart.bet.controller.LottoController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.mockito.stubbing.OngoingStubbing;
import org.springframework.data.util.Streamable;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@ExtendWith(MockitoExtension.class)
public class LottoControllerTest {

    @Mock(lenient = true)
    private ULottoService ulottoService;

    @Mock(lenient = true)
    private BetRepository betRepository;

    @Mock(lenient = true)
    private ConsumerService consumerService;

    @Mock(lenient = true)
    private LottoService lottoService;

    @Mock(lenient = true)
    private CompanyAccountService transferService;

    @InjectMocks
    private LottoController lottoController;

    private MockMvc mockMvc;
    private MockHttpSession session;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(lottoController).build();
        session = new MockHttpSession();
    }

    @Test
    public void testLottoCatalog() throws Exception {
        Lotto mockLotto = new Lotto();
        List<Lotto> lottoList = new ArrayList<>(Arrays.asList(mockLotto));
        when(lottoService.getLottoList()).thenReturn(lottoList);

        mockMvc.perform(get("/lotto/")
                .session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("lotto"))
                .andExpect(model().attributeExists("bets"))
                .andExpect(model().attributeExists("currentTime"));
    }


/*     @Test
    public void testSubmitLottoWithValidData() throws Exception {
        
        Principal mockPrincipal = mock(Principal.class);
        when(mockPrincipal.getName()).thenReturn("testUser");
    
        
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(new UsernamePasswordAuthenticationToken(mockPrincipal, null));
        SecurityContextHolder.setContext(securityContext);
    
        Lotto mockLotto = new Lotto();
        when(lottoService.getLottoList()).thenReturn(Arrays.asList(mockLotto));
    
        Consumer mockConsumer = mock(Consumer.class);
        when(consumerService.getConsumer(any())).thenReturn(mockConsumer);
    
        when(betRepository.findAll()).thenReturn(Streamable.of(mockLotto));
        when(transferService.withdrawal(any(), anyInt())).thenReturn(true);
    
        doNothing().when(ulottoService).save(any());
    
        mockMvc.perform(post("/lotto/submit")
                .param("superNumber", "7")
                .param("time", "1")
                .param("selectedNumbers", "1", "2", "3", "4", "5", "6")
                .session(session))  
                .andExpect(status().isOk())
                .andExpect(view().name("lotto"))
                .andExpect(model().attribute("message", "Tipp erfolgreich übermittelt!"));
    
        verify(transferService, times(1)).withdrawal(any(), eq(10));
        verify(ulottoService, times(1)).save(any());
    }
    
    
    @Test
    public void testSubmitLottoWithInvalidData() throws Exception {
        Principal mockPrincipal = mock(Principal.class);
        when(mockPrincipal.getName()).thenReturn("testUser");

        Lotto mockLotto = new Lotto();
        when(lottoService.getLottoList()).thenReturn(Arrays.asList(mockLotto));

        when(betRepository.findAll()).thenReturn(Streamable.of(mockLotto));
        when(consumerService.getConsumer(any())).thenReturn(mock(Consumer.class));
        when(transferService.withdrawal(any(), anyInt())).thenReturn(true);

        mockMvc.perform(post("/lotto/submit")
                .param("superNumber", "7")
                .param("time", "1")
                .session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("lotto"))
                .andExpect(model().attribute("error", "Du musst Zahlen auswählen."));
        
        verify(ulottoService, never()).save(any());
    } */

/*     @Test
    public void testSubmitLottoWithIncorrectNumberCount() throws Exception {
        Principal mockPrincipal = mock(Principal.class);
        when(mockPrincipal.getName()).thenReturn("testUser");

        Lotto mockLotto = new Lotto();
        when(lottoService.getLottoList()).thenReturn(Arrays.asList(mockLotto));

        when(betRepository.findAll()).thenReturn(Streamable.of(mockLotto));
        when(consumerService.getConsumer(any())).thenReturn(mock(Consumer.class));
        when(transferService.withdrawal(any(), anyInt())).thenReturn(true);

        mockMvc.perform(post("/lotto/submit")
                .param("superNumber", "7")
                .param("time", "1")
                .param("selectedNumbers", "1", "2", "3", "4", "5")
                .session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("lotto"))
                .andExpect(model().attribute("error", "Du musst genau 6 Zahlen auswählen."));

        verify(ulottoService, never()).save(any());
    } */
}
