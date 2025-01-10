package kickstart.BetTest;

import kickstart.bank.CompanyAccountService;
import kickstart.bet.UBetService;
import kickstart.bet.repository.USoccerBetRepo;
import kickstart.bet.repository.ULottoRepo;
import kickstart.user.data.Consumer;
import kickstart.bet.Bet;
import kickstart.bet.UBet;
import kickstart.bet.USoccerBet;
import kickstart.bet.ULotto;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach; 
import org.mockito.MockitoAnnotations; 

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UBetServiceTest {

    @Test
    void testGetUBetsbyConsumer() {
        
        USoccerBetRepo mockUSoccerBetRepo = mock(USoccerBetRepo.class);
        ULottoRepo mockULottoRepo = mock(ULottoRepo.class);
        CompanyAccountService mockCompanyAccountService = mock(CompanyAccountService.class);
        Consumer mockConsumer = mock(Consumer.class);

        USoccerBet mockSoccerBet = mock(USoccerBet.class);

        when(mockUSoccerBetRepo.findByConsumer(mockConsumer)).thenReturn(Arrays.asList(mockSoccerBet));

        UBetService uBetService = new UBetService(mockUSoccerBetRepo, mockULottoRepo, mockCompanyAccountService);

        List<UBet> uBets = uBetService.getUBetsbyConsumer(mockConsumer);

        assertEquals(1, uBets.size());
        verify(mockUSoccerBetRepo).findByConsumer(mockConsumer);
        verify(mockULottoRepo).findByConsumer(mockConsumer);
    }

    @Test
    void testGetUBetsbyConsumerEmptyRepositories() {
        USoccerBetRepo mockUSoccerBetRepo = mock(USoccerBetRepo.class);
        ULottoRepo mockULottoRepo = mock(ULottoRepo.class);
        CompanyAccountService mockCompanyAccountService = mock(CompanyAccountService.class);
        Consumer mockConsumer = mock(Consumer.class);

        when(mockUSoccerBetRepo.findByConsumer(mockConsumer)).thenReturn(Arrays.asList());
        when(mockULottoRepo.findByConsumer(mockConsumer)).thenReturn(Arrays.asList());

        UBetService uBetService = new UBetService(mockUSoccerBetRepo, mockULottoRepo, mockCompanyAccountService);

        List<UBet> uBets = uBetService.getUBetsbyConsumer(mockConsumer);

        assertTrue(uBets.isEmpty(), "List should be empty when no bets are found");
    }

    @Test
    void testRemoveUBetByIdSoccerBetBeforeGame() {
        USoccerBetRepo mockUSoccerBetRepo = mock(USoccerBetRepo.class);
        ULottoRepo mockULottoRepo = mock(ULottoRepo.class);
        CompanyAccountService mockCompanyAccountService = mock(CompanyAccountService.class);
        Consumer mockConsumer = mock(Consumer.class);

        USoccerBet mockSoccerBet = mock(USoccerBet.class);
        UBet mockUBet = mock(UBet.class);
        Bet mockBet = mock(Bet.class);
        
        when(mockSoccerBet.getID()).thenReturn(1L);
        when(mockSoccerBet.getConsumer()).thenReturn(mockConsumer);
        when(mockSoccerBet.getOriginal()).thenReturn(mockBet);
        when(mockBet.getEndDate()).thenReturn(LocalDateTime.now().plusMinutes(10)); // Время окончания через 10 минут
        
        when(mockUSoccerBetRepo.findAll()).thenReturn(Arrays.asList(mockSoccerBet));

        UBetService uBetService = new UBetService(mockUSoccerBetRepo, mockULottoRepo, mockCompanyAccountService);

        boolean result = uBetService.removeUBetById(1L);

        assertTrue(result, "Bet should be removed successfully");
        verify(mockUSoccerBetRepo).delete(mockSoccerBet);
        verify(mockCompanyAccountService).deposit(mockConsumer, mockSoccerBet.getMoneyBet());
    }

    @Test
    void testRemoveUBetByIdSoccerBetTooLate() {
        USoccerBetRepo mockUSoccerBetRepo = mock(USoccerBetRepo.class);
        ULottoRepo mockULottoRepo = mock(ULottoRepo.class);
        CompanyAccountService mockCompanyAccountService = mock(CompanyAccountService.class);
        Consumer mockConsumer = mock(Consumer.class);

        USoccerBet mockSoccerBet = mock(USoccerBet.class);
        Bet mockBet = mock(Bet.class);

        when(mockSoccerBet.getID()).thenReturn(1L);
        when(mockSoccerBet.getConsumer()).thenReturn(mockConsumer);
        when(mockSoccerBet.getOriginal()).thenReturn(mockBet);
        when(mockBet.getEndDate()).thenReturn(LocalDateTime.now().plusMinutes(4)); // Время окончания через 4 минуты (слишком поздно)
        
        when(mockUSoccerBetRepo.findAll()).thenReturn(Arrays.asList(mockSoccerBet));

        UBetService uBetService = new UBetService(mockUSoccerBetRepo, mockULottoRepo, mockCompanyAccountService);

        boolean result = uBetService.removeUBetById(1L);

        assertFalse(result, "Bet removal should be blocked because the game starts in less than 5 minutes");
        verify(mockUSoccerBetRepo, never()).delete(mockSoccerBet);
        verify(mockCompanyAccountService, never()).deposit(mockConsumer, 10.0);
    }

    @Test
    void testGetUBetByIdFound() {
        USoccerBetRepo mockUSoccerBetRepo = mock(USoccerBetRepo.class);
        ULottoRepo mockULottoRepo = mock(ULottoRepo.class);
        CompanyAccountService mockCompanyAccountService = mock(CompanyAccountService.class);
        Consumer mockConsumer = mock(Consumer.class);

        USoccerBet mockSoccerBet = mock(USoccerBet.class);
        when(mockSoccerBet.getID()).thenReturn(1L);
        when(mockUSoccerBetRepo.findAll()).thenReturn(Arrays.asList(mockSoccerBet));

        UBetService uBetService = new UBetService(mockUSoccerBetRepo, mockULottoRepo, mockCompanyAccountService);

        UBet result = uBetService.getUBetById(1L);

        assertNotNull(result, "Bet should be found");
        assertEquals(1L, result.getID());
    }

    @Test
    void testGetUBetByIdNotFound() {
        USoccerBetRepo mockUSoccerBetRepo = mock(USoccerBetRepo.class);
        ULottoRepo mockULottoRepo = mock(ULottoRepo.class);
        CompanyAccountService mockCompanyAccountService = mock(CompanyAccountService.class);

        when(mockUSoccerBetRepo.findAll()).thenReturn(Arrays.asList());

        UBetService uBetService = new UBetService(mockUSoccerBetRepo, mockULottoRepo, mockCompanyAccountService);

        UBet result = uBetService.getUBetById(1L);

        assertNull(result, "Bet should not be found");
    }

    @Test
    void testCountLottoTickets() {
        ULottoRepo mockULottoRepo = mock(ULottoRepo.class);
        when(mockULottoRepo.count()).thenReturn(5L);

        UBetService uBetService = new UBetService(mock(USoccerBetRepo.class), mockULottoRepo, mock(CompanyAccountService.class));

        int result = uBetService.countLottoTickets();

        assertEquals(5, result, "Lotto tickets count should be 5");
    }

    @Test
    void testRemoveUBetByIdULottoBeforeDraw() {
        ULottoRepo mockULottoRepo = mock(ULottoRepo.class);
        CompanyAccountService mockCompanyAccountService = mock(CompanyAccountService.class);
        Consumer mockConsumer = mock(Consumer.class);

        ULotto mockULotto = mock(ULotto.class);
        Bet mockBet = mock(Bet.class);

        when(mockULotto.getID()).thenReturn(1L);
        when(mockULotto.getConsumer()).thenReturn(mockConsumer);
        when(mockULotto.getOriginal()).thenReturn(mockBet);
        when(mockBet.getEndDate()).thenReturn(LocalDateTime.now().plusMinutes(10)); // Время окончания через 10 минут

        when(mockULottoRepo.findAll()).thenReturn(Arrays.asList(mockULotto));

        UBetService uBetService = new UBetService(mock(USoccerBetRepo.class), mockULottoRepo, mockCompanyAccountService);

        boolean result = uBetService.removeUBetById(1L);

        assertTrue(result, "Lotto bet should be removed successfully");
        verify(mockULottoRepo).delete(mockULotto);
        verify(mockCompanyAccountService).deposit(mockConsumer, 10.0);
    }

    @Test
    void testRemoveUBetByIdULottoTooLate() {
        ULottoRepo mockULottoRepo = mock(ULottoRepo.class);
        CompanyAccountService mockCompanyAccountService = mock(CompanyAccountService.class);
        Consumer mockConsumer = mock(Consumer.class);

        ULotto mockULotto = mock(ULotto.class);
        Bet mockBet = mock(Bet.class);

        when(mockULotto.getID()).thenReturn(1L);
        when(mockULotto.getConsumer()).thenReturn(mockConsumer);
        when(mockULotto.getOriginal()).thenReturn(mockBet);
        when(mockBet.getEndDate()).thenReturn(LocalDateTime.now().plusMinutes(4)); // Время окончания через 4 минуты (слишком поздно)

        when(mockULottoRepo.findAll()).thenReturn(Arrays.asList(mockULotto));

        UBetService uBetService = new UBetService(mock(USoccerBetRepo.class), mockULottoRepo, mockCompanyAccountService);

        boolean result = uBetService.removeUBetById(1L);

        assertFalse(result, "Lotto bet removal should be blocked because the draw is in less than 5 minutes");
        verify(mockULottoRepo, never()).delete(mockULotto);
        verify(mockCompanyAccountService, never()).deposit(mockConsumer, 10.0);
    }

    @Test
    void testRemoveUBetByIdInvalidType() {
        USoccerBetRepo mockUSoccerBetRepo = mock(USoccerBetRepo.class);
        ULottoRepo mockULottoRepo = mock(ULottoRepo.class);
        CompanyAccountService mockCompanyAccountService = mock(CompanyAccountService.class);
        Consumer mockConsumer = mock(Consumer.class);

        UBet mockUBet = mock(UBet.class);
        when(mockUBet.getID()).thenReturn(999L);

        UBetService uBetService = new UBetService(mockUSoccerBetRepo, mockULottoRepo, mockCompanyAccountService);

        boolean result = uBetService.removeUBetById(999L);

        assertFalse(result, "Bet should not be removed if it's not a valid type");
    }


/*     @Test
    void testRemoveUBetById() {

        USoccerBetRepo mockUSoccerBetRepo = mock(USoccerBetRepo.class);
        ULottoRepo mockULottoRepo = mock(ULottoRepo.class);
        CompanyAccountService mockCompanyAccountService = mock(CompanyAccountService.class);
        Consumer mockConsumer = mock(Consumer.class);
        
        USoccerBet mockSoccerBet = mock(USoccerBet.class);
        when(mockSoccerBet.getID()).thenReturn(1L);
        when(mockSoccerBet.getConsumer()).thenReturn(mockConsumer);
    

        Bet mockBet = mock(Bet.class);
        when(mockBet.getEndDate()).thenReturn(LocalDateTime.now().plusMinutes(10)); // Настройка даты окончания
        
        UBet mockUBet = mock(UBet.class);
        when(mockUBet.getID()).thenReturn(1L);
        when(mockUBet.getConsumer()).thenReturn(mockConsumer);
        when(mockUBet.getOriginal()).thenReturn(mockBet); // Устанавливаем поведение для getOriginal
        
        when(mockUSoccerBetRepo.findAll()).thenReturn(Arrays.asList(mockSoccerBet));
        

        UBetService uBetService = new UBetService(mockUSoccerBetRepo, mockULottoRepo, mockCompanyAccountService);
    

        boolean result = uBetService.removeUBetById(1L);

        assertTrue(result);
        verify(mockUSoccerBetRepo).delete(mockSoccerBet);
        verify(mockCompanyAccountService).deposit(mockConsumer, 10.0);
    } */
    

}
