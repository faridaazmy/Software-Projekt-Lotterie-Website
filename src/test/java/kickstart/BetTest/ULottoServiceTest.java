package kickstart.BetTest;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import kickstart.bank.CompanyAccountService;
import kickstart.bank.CompanyAccountRepository;
import kickstart.bet.repository.ULottoRepo;
import kickstart.bet.repository.BetRepository;
import kickstart.bet.*;
import kickstart.user.service.ConsumerService;
import kickstart.user.data.*;
import org.javamoney.moneta.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.time.LocalDateTime;
import java.util.List;

public class ULottoServiceTest {

    @InjectMocks
    private ULottoService uLottoService;

    @Mock
    private CompanyAccountService companyAccountService;

    @Mock
    private CompanyAccountRepository companyAccountRepository;

    @Mock
    private ULottoRepo uLottoRepo;

    @Mock
    private BetRepository betRepository;

    @Mock
    private ConsumerService consumerService;

    @Mock
    private Lotto lotto;

    @Mock
    private ULotto uLotto;

    @Mock
    private Consumer consumer;  // Мок абстрактного класса Consumer

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

	@Test
	void testEnded_SingleCorrectGuess() {
		// Setup
		List<Integer> lotteryDrawing = List.of(1, 2, 3, 4, 5, 6, 7); // Sample drawing
		LocalDateTime endDate = LocalDateTime.of(2025, 1, 10, 12, 0, 0, 0);  // Set a valid end date
		when(lotto.getWinningNumbers()).thenReturn(List.of(1, 2, 3, 4, 5, 6, 7));
		when(lotto.getEndDate()).thenReturn(endDate);  // Mock end date to avoid NullPointerException
		when(uLotto.getDetails()).thenReturn(new int[]{1, 2, 3, 4, 5, 6, 7}); // Simulating a correct bet
		when(uLotto.getConsumer()).thenReturn(consumer);  // Return mocked consumer
		when(companyAccountService.pay(consumer, 10)).thenReturn(true); // Mocking successful payment
		
		// Mock behavior for getOriginal() to match lotto
		when(uLotto.getOriginal()).thenReturn(lotto);  // Ensure that getOriginal() returns the lotto mock
		
		// Mock behavior for findAll() to return a list containing uLotto
		when(uLottoRepo.findAll()).thenReturn(List.of(uLotto)); // Simulate a scenario where ULotto exists
		
		// Execute
		uLottoService.ended(lotteryDrawing, lotto);
		
		// Verify interactions
		verify(uLottoRepo, times(1)).save(any(ULotto.class));  // Ensure save was called
		
		// Fix the matcher issue: Use matchers for all arguments
		verify(companyAccountService, times(1)).payOut(any(Consumer.class), eq(1.6E7d)); // Correct matcher usage
	}
	
	

/* 	@Test
	void testEnded_SuperCorrectGuess() {
		// Setup
		List<Integer> lotteryDrawing = List.of(1, 2, 3, 4, 5, 6, 7); // Sample drawing
		when(lotto.getWinningNumbers()).thenReturn(List.of(1, 2, 3, 4, 5, 6, 7));
		when(uLotto.getDetails()).thenReturn(new int[]{1, 2, 3, 4, 5, 6, 7}); // Super correct bet
		when(uLotto.getConsumer()).thenReturn(consumer);  // Return mocked consumer
		when(companyAccountService.pay(consumer, 10)).thenReturn(true);
		
		// Mock behavior for getOriginal() to match lotto
		when(uLotto.getOriginal()).thenReturn(lotto);  // Ensure that getOriginal() returns the lotto mock
		
		// Mock behavior for findAll() to return a list containing uLotto
		when(uLottoRepo.findAll()).thenReturn(List.of(uLotto)); // Simulate a scenario where ULotto exists
		
		// Ensure that save does nothing (if it returns void)
		doNothing().when(uLottoRepo).save(any(ULotto.class)); // Mock save with doNothing()
	
		// Execute
		uLottoService.ended(lotteryDrawing, lotto);
		
		// Verify interactions
		verify(uLottoRepo, times(1)).save(any(ULotto.class));  // Ensure save was called
		verify(companyAccountService, times(1)).payOut(any(), eq(16000000.0)); // Payout should be doubled
	} */
	
	
	

    @Test
    void testEnded_NoCorrectGuess() {
        // Setup
        List<Integer> lotteryDrawing = List.of(1, 2, 3, 4, 5, 6, 7); // Sample drawing
        when(lotto.getWinningNumbers()).thenReturn(List.of(1, 2, 3, 4, 5, 6, 7));
        when(uLotto.getDetails()).thenReturn(new int[]{8, 9, 10, 11, 12, 13, 14}); // Incorrect bet
        when(uLotto.getConsumer()).thenReturn(consumer);  // Return mocked consumer

        // Execute
        uLottoService.ended(lotteryDrawing, lotto);

        // Verify that no payout is done
        verify(companyAccountService, times(0)).payOut(any(), anyDouble()); // No payout should happen
    }

/* 	@Test
	void testEnded_BetWithWeeksRemaining() {
		// Setup
		List<Integer> lotteryDrawing = List.of(1, 2, 3, 4, 5, 6, 7); // Sample drawing
		when(lotto.getWinningNumbers()).thenReturn(List.of(1, 2, 3, 4, 5, 6, 7));
		when(uLotto.getDetails()).thenReturn(new int[]{1, 2, 3, 4, 5, 6, 7});
		when(uLotto.getConsumer()).thenReturn(consumer);  // Return mocked consumer
		when(uLotto.getWeeks()).thenReturn(3); // Bet with 3 weeks remaining
		when(companyAccountService.pay(consumer, 10)).thenReturn(true);
	
		// Mock behavior for getOriginal() to match lotto
		when(uLotto.getOriginal()).thenReturn(lotto);  // Ensure that getOriginal() returns the lotto mock
	
		// Mock behavior for findAll() to return a list containing uLotto
		when(uLottoRepo.findAll()).thenReturn(List.of(uLotto)); // Simulate a scenario where ULotto exists
	
		// Ensure that save is called
		doNothing().when(uLottoRepo).save(any(ULotto.class));
	
		// Execute
		uLottoService.ended(lotteryDrawing, lotto);
	
		// Verify that save was called to create a new bet for the next week
		verify(uLottoRepo, times(1)).save(any(ULotto.class)); // Ensure save was called after 3 weeks
	} */
	
}
