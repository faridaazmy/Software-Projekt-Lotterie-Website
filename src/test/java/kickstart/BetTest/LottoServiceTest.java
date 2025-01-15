package kickstart.BetTest;

import kickstart.bet.repository.BetRepository;
import kickstart.bet.*;
import org.javamoney.moneta.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.util.Streamable;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LottoServiceTest {

    @Mock
    private BetRepository betRepository;

    @Mock
    private BetService betService;

    @Mock
    private ULottoService ulottoService;

    @InjectMocks
    private LottoService lottoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

/*     @Test
    void testGetLottoList() {
        // Arrange
        Lotto lotto1 = new Lotto(Money.of(10, "EUR"), Money.of(1000, "EUR"), "Lotto1", LocalDateTime.now().plusDays(5));
        Lotto lotto2 = new Lotto(Money.of(10, "EUR"), Money.of(2000, "EUR"), "Lotto2", LocalDateTime.now().plusDays(10));
        List<Bet> bets = List.of(lotto1, lotto2);
        when(betRepository.findAll()).thenReturn(Streamable.of(bets));

        // Act
        List<Lotto> result = lottoService.getLottoList();

        // Assert
        assertEquals(2, result.size());
        assertEquals("Lotto1", result.get(0).getName());
        assertEquals("Lotto2", result.get(1).getName());
        verify(betRepository, times(1)).findAll();
    }


    @Test
    void testInitLottoGeneratesWinningNumbers() {
        // Arrange
        Lotto existingLotto = new Lotto(Money.of(10, "EUR"), Money.of(1000, "EUR"), "Lotto1", LocalDateTime.now().minusDays(1));
        when(betRepository.findAll()).thenReturn(Streamable.of(existingLotto));

        // Act
        lottoService.initLotto();

        // Assert
        Set<Integer> winningNumbers = new HashSet<>(existingLotto.getWinningNumbers()); // Ensure that the winning numbers are not null
        assertEquals(7, winningNumbers.size(), "Winning numbers should be exactly 7");
        verify(ulottoService, times(1)).ended(anyList(), eq(existingLotto));
    } */
}
