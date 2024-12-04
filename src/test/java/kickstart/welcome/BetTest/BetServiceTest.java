package kickstart.welcome.BetTest;

import kickstart.bet.BetRepository;
import kickstart.bet.BetService;
import kickstart.bet.SoccerBet;
import org.json.JSONArray;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.net.URL;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

public class BetServiceTest {

	@InjectMocks
	private BetService betService;

	@Mock
	private BetRepository betRepository;

	public BetServiceTest() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testInitSoccerBets() throws Exception {
		betService.initSoccerBets();
		verify(betRepository, atLeastOnce()).save(any(SoccerBet.class));
	}

	@Test
	void testStream() throws Exception {
		URL url = new URL("http://example.com");
		JSONArray jsonArray = betService.stream(url);
		assertNotNull(jsonArray);
	}
}
