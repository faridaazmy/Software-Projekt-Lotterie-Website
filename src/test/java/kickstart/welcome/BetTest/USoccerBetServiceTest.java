package kickstart.welcome.BetTest;

import kickstart.bet.USoccerBet;
import kickstart.bet.repository.USoccerBetRepo;
import kickstart.bet.USoccerBetService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;

public class USoccerBetServiceTest {

	@InjectMocks
	private USoccerBetService uSoccerBetService;

	@Mock
	private USoccerBetRepo uSoccerBetRepo;

	public USoccerBetServiceTest() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testSave() {
		USoccerBet uSoccerBet = new USoccerBet();
		uSoccerBetService.save(uSoccerBet);
		verify(uSoccerBetRepo, times(1)).save(uSoccerBet);
	}
}
