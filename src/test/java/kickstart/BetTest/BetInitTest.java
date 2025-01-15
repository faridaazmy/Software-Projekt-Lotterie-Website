package kickstart.BetTest;

import kickstart.bet.BetInit;
import kickstart.bet.BetService;
import kickstart.bank.service.TransferService;
import kickstart.bet.LottoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.mockito.Mockito.*;

public class BetInitTest {

    @InjectMocks
    private BetInit betInit;

    @Mock
    private BetService betService;

    @Mock
    private TransferService transferService;

    @Mock
    private LottoService lottoService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testUpdateBets() throws Exception {
        doNothing().when(betService).initSoccerBets();
        doNothing().when(betService).initSoccerBetsResult();
        doNothing().when(betService).payOutSoccerBets();
        doNothing().when(transferService).payOutBettingGroups();

        betInit.updateBets();

        verify(betService, times(1)).initSoccerBets();
        verify(betService, times(1)).initSoccerBetsResult();
        verify(betService, times(1)).payOutSoccerBets();
        verify(transferService, times(1)).payOutBettingGroups();
    }

    @Test
    void testRunOnStartup() throws Exception {
        doNothing().when(betService).initSoccerBets();
        doNothing().when(betService).initSoccerBetsResult();
        doNothing().when(betService).payOutSoccerBets();
        doNothing().when(transferService).payOutBettingGroups();
        doNothing().when(lottoService).initLotto();

        betInit.runOnStartup();

        verify(betService, times(1)).initSoccerBets();
        verify(betService, times(1)).initSoccerBetsResult();
        verify(betService, times(1)).payOutSoccerBets();
        verify(transferService, times(1)).payOutBettingGroups();
        verify(lottoService, times(1)).initLotto(); 
    }
}
