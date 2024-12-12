package kickstart.welcome.BetTest;

import kickstart.bet.BetInit;
import kickstart.bet.BetService;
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

	public BetInitTest() {
		MockitoAnnotations.openMocks(this);
	}
/*
	@Test
	void testUpdateBets() throws Exception {
		doNothing().when(betService).initSoccerBets();
		betInit.updateBets();
		verify(betService, times(1)).initSoccerBets();
	}*/
}
