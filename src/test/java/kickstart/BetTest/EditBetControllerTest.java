package kickstart.BetTest;

import kickstart.bet.*;
import kickstart.bet.repository.ULottoRepo;
import kickstart.bet.controller.EditBetController; // Corrected import
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class EditBetControllerTest {

    @Mock
    private LottoService lottoService;

    @Mock
    private UBetService ubetService;

    @Mock
    private ULottoRepo uLottoRepo;

    @InjectMocks
    private EditBetController editBetController;

    private MockMvc mockMvc;

    private MockHttpSession session;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(editBetController).build();
        session = new MockHttpSession();
    }

    @Test
    public void testShowEditPage() throws Exception {
        Lotto mockLotto = new Lotto();
        LocalDate localDate = LocalDate.now();
        LocalDateTime localDateTime = localDate.atStartOfDay();
        mockLotto.setEndDate(localDateTime);
        when(lottoService.getLottoList()).thenReturn(List.of(mockLotto));

        mockMvc.perform(get("/editbet/")
                .session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("editbet"))
                .andExpect(model().attributeExists("bets"))
                .andExpect(model().attributeExists("currentTime"));
    }

/*     @Test
    public void testEditBetWithValidData() throws Exception {
        Long betId = 1L;
        session.setAttribute("editBetId", betId);
    
        ULotto mockULotto = new ULotto();
        when(ubetService.getULottoById(betId)).thenReturn(mockULotto);
        
        Lotto mockLotto = new Lotto();
        LocalDate localDate = LocalDate.now();
        LocalDateTime localDateTime = localDate.atStartOfDay();
        mockLotto.setEndDate(localDateTime);
    

        when(lottoService.getLottoList()).thenReturn(List.of(mockLotto));
    
  
        mockMvc.perform(post("/editbet/submit")
                .param("selectedNumbers", "1", "2", "3", "4", "5", "6")
                .param("superNumber", "7")
                .session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("editbet"))
                .andExpect(model().attribute("message", "Wetten wurden erfolgreich bearbeitet."));
        
        verify(uLottoRepo, times(1)).save(mockULotto);
    } */
    


 /*    @Test
    public void testEditBetWithInvalidData() throws Exception {
        Long betId = 1L;
        session.setAttribute("editBetId", betId);

        ULotto mockULotto = new ULotto();
        when(ubetService.getULottoById(betId)).thenReturn(mockULotto);

        Lotto mockLotto = new Lotto();

        LocalDate localDate = LocalDate.now();
        LocalDateTime localDateTime = localDate.atStartOfDay();

        mockLotto.setEndDate(localDateTime);
        when(lottoService.getLottoList()).thenReturn(List.of(mockLotto));

        mockMvc.perform(post("/editbet/submit")
                .param("selectedNumbers", "1", "2", "3", "4", "5")
                .param("superNumber", "7")
                .session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("editbet"))
                .andExpect(model().attribute("error", "Bitte wähle mindestens 6 Zahlen aus."));
        
        verify(uLottoRepo, never()).save(any());
    } */
}
