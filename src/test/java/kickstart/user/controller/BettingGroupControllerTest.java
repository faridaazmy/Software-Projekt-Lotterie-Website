package kickstart.user.controller;

import kickstart.user.data.BettingGroup;
import kickstart.user.data.Customer;
import kickstart.user.data.CustomerToBettingGroup;
import kickstart.user.service.BettingGroupService;
import kickstart.user.service.ConsumerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.security.Principal;
import java.util.Collections;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class BettingGroupControllerTest {

	@Mock
	private BettingGroupService bettingGroupService;

	@Mock
	private ConsumerService consumerService;

	@Mock
	private Model model;

	@Mock
	private Principal principal;

	@InjectMocks
	private BettingGroupController bettingGroupController;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void generateMemberPasswordTest() {
		String ID = "1";
		String memberPassword = "password123";
		when(principal.getName()).thenReturn("user1");
		when(bettingGroupService.distributeMemberPassword("user1", Long.parseLong(ID))).thenReturn(memberPassword);

		String result = bettingGroupController.generateMemberPassword(model, principal, ID, new Customer());

		verify(model).addAttribute("memberPassword", memberPassword);
		assertEquals("redirect:/group/members", result);
	}

	@Test
	void warnMemberTest() {
		String ID = "1";
		when(principal.getName()).thenReturn("user1");

		String result = bettingGroupController.warnMember(principal, ID, new Customer());

		verify(bettingGroupService).warnMember("user1", Long.parseLong(ID));
		assertEquals("redirect:/group/members", result);
	}

	@Test
	void kickMemberTest() {
		String ID = "1";
		when(principal.getName()).thenReturn("user1");

		String result = bettingGroupController.kickMember(principal, ID, new Customer());

		verify(bettingGroupService).kickMember("user1", Long.parseLong(ID));
		assertEquals("redirect:/group/members", result);
	}

	@Test
	void calculateBetTest() {
		String betAmountStr = "100";
		double betAmount = 100.0;
		double expectedWin = betAmount * 1.70;

		String result = bettingGroupController.calculateBet(betAmountStr, model);

		verify(model).addAttribute("betAmount", String.format("%.2f", betAmount));
		verify(model).addAttribute("possibleWin", String.format("%.2f", expectedWin));
		assertEquals("gewinngemeinschaft", result);
	}

	@Test
	void calculateBet_HandleInvalidBetAmountTest() {
		String betAmountStr = "invalid";

		String result = bettingGroupController.calculateBet(betAmountStr, model);

		verify(model).addAttribute("error", "Ungültiger Betrag. Bitte geben Sie eine Zahl ein.");
		assertEquals("gewinngemeinschaft", result);
	}
}


