package kickstart.BetTest;

import kickstart.bet.*;
import kickstart.bet.repository.BetRepository;
import kickstart.bet.repository.SoccerBetResultRepo;
import kickstart.bet.repository.USoccerBetRepo;
import kickstart.bank.CompanyAccountService;
import kickstart.user.service.ConsumerService;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;
import org.springframework.data.util.Streamable;

public class BetServiceTest {

    @InjectMocks
    private BetService betService;

    @Mock
    private BetRepository betRepository;

    @Mock
    private SoccerBetResultRepo soccerBetResultRepository;

    @Mock
    private USoccerBetRepo uSoccerBetRepository;

    @Mock
    private CompanyAccountService transferService;

    @Mock
    private ConsumerService consumerService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }
	/*
    @Test
    void testInitSoccerBets() throws Exception {
        // Act
        betService.initSoccerBets();
        
        // Assert
        verify(betRepository, atLeastOnce()).save(any(SoccerBet.class));
    }
	*/
	@Test
	void testCreateLotto() {
		// Arrange
		Lotto lotto = new Lotto();
		
		// Act
		betService.createLotto(lotto);
		
		// Assert
		verify(betRepository, times(1)).save(lotto);
	}

	

	

/*     @Test
	void testStream() throws IOException {
		// Arrange
		String mockJson = "[{\"key\": \"value\"}]";
		URL mockUrl = mock(URL.class);

		when(mockUrl.openStream()).thenReturn(
			new ByteArrayInputStream(mockJson.getBytes())
		);

		// Act
		JSONArray result = betService.stream(mockUrl);

		// Assert
		assertEquals(1, result.length());
		assertEquals("value", result.getJSONObject(0).getString("key"));
	} */


    @Test
    void testSaveLotto() {
        // Arrange
        Lotto lotto = new Lotto();

        // Act
        betService.saveLotto(lotto);

        // Assert
        verify(betRepository).save(lotto);
    }

	@Test
	void testFindSoccerBets() {
		// Arrange
		SoccerBet bet = mock(SoccerBet.class);
		Bet genericBet = bet;
		Streamable<Bet> streamableBets = Streamable.of(genericBet);
		when(betRepository.findAll()).thenReturn(streamableBets);

		// Act
		List<SoccerBet> result = betService.findSoccerBets();

		// Assert
		assertEquals(1, result.size());
		assertEquals(bet, result.get(0));
	}


/*     @Test
    void testInitSoccerBetsResult() throws Exception {
        // Arrange
        JSONArray mockArray = new JSONArray("[{\"id\": \"123\", \"completed\": true, \"scores\": []}]");
        when(betService.stream(any(URL.class))).thenReturn(mockArray);

        // Act
        betService.initSoccerBetsResult();

        // Assert
        verify(soccerBetResultRepository, atLeastOnce()).save(any(SoccerBetResultTest.class));
    }
 */
/* 	@Test
	void testPayOutSoccerBets() {
		// Arrange
		SoccerBet soccerBet = mock(SoccerBet.class);
		USoccerBet uSoccerBet = mock(USoccerBet.class);
		SoccerBetResultTest soccerBetResult = mock(SoccerBetResultTest.class);

		List<USoccerBet> uSoccerBets = List.of(uSoccerBet);
		List<SoccerBetResultTest> soccerBetResults = List.of(soccerBetResult);
		Streamable<Bet> soccerBets = Streamable.of(soccerBet);


		when(uSoccerBetRepository.findAll()).thenReturn(uSoccerBets); // Исправлено
		when(soccerBetResultRepository.findAll()).thenReturn(soccerBetResults); // Исправлено
		when(betRepository.findAll()).thenReturn(soccerBets); // Исправлено

		when(uSoccerBet.getOriginal()).thenReturn(mock(SoccerBet.class));
		when(soccerBetResult.getJsonId()).thenReturn("123");
		when(soccerBet.getJsonId()).thenReturn("123");

		// Act
		betService.payOutSoccerBets();

		// Assert
		verify(transferService, atLeastOnce()).pay(any(), anyInt());
		verify(uSoccerBetRepository, atLeastOnce()).save(any(USoccerBet.class));
	}
 */}
