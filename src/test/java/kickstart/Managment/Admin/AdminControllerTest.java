package kickstart.Managment.Admin;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class AdminControllerTest {

    private AdminController adminController;

    @Mock
    private Model model;
	/*
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        adminController =  new AdminController();
    }*/
    @Test
    void testGetAdminPanel() {
        // Act
        String viewName = adminController.getAdminPanel(model);

        // Assert
        assertEquals("admin_panel", viewName);
        verify(model, times(1)).addAttribute(eq("lottoStats"), any(LottoStats.class));
        verify(model, times(1)).addAttribute(eq("soccerStats"), any(SoccerStats.class));
        verify(model, times(1)).addAttribute("title", "Admin Panel");
    }

    /*@Test
    void testInputWinningValues() {
        // Arrange
        int number1 = 5, number2 = 10, number3 = 15, number4 = 20, number5 = 25, number6 = 30;

        // Act
        String redirect = adminController.inputWinningValues(number1, number2, number3, number4, number5, number6, model);

        // Assert
        assertEquals("redirect:/admin", redirect);
        verify(model, times(1)).addAttribute("title", "Admin Panel");
    }*/
}
