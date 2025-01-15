package kickstart.bank;

import kickstart.bank.controller.TransferController;
import kickstart.bank.data.Coupon;
import kickstart.bank.service.CouponService;
import kickstart.bank.service.TransferService;
import kickstart.user.data.Consumer;
import kickstart.user.service.ConsumerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.UserAccountManagement;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.ui.Model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class TransferControllerTests {
	@InjectMocks
	private TransferController transferController;
	@Mock
	private TransferService transferService;
	@Mock
	private Authentication authentication;
	@Mock
	private SecurityContext securityContext;
	@Mock
	private Model model;
	@Mock
	private ConsumerService consumerService;
	@Mock
	private UserAccountManagement userAccountManagement;
	@Mock
	private UserDetails userDetails;
	@Mock
	private CouponService couponService;

	@BeforeEach
	void setup() {
		MockitoAnnotations.openMocks(this);

		SecurityContextHolder.setContext(securityContext);
		when(securityContext.getAuthentication()).thenReturn(authentication);

	}

	@Test
	public void testMakeWithdrawal() {
		when(authentication.getName()).thenReturn("testUser");
		when(transferService.processWithdrawal(100.0, "testUser", model)).thenReturn("success");

		String withdrawal = transferController.makeWithdrawal(100.0, model);

		assertEquals("redirect:/customerTransfer", withdrawal);
	}



	@Test
	public void makeDeposit() {
		when(authentication.getName()).thenReturn("testUser");
		when(transferService.processDeposit(200.0, model, "testUser")).thenReturn("success");

		String result = transferController.makeDeposit(200.0, model);

		assertEquals("redirect:/customerTransfer", result);
	}

	@Test
	void showTransferPage() {
		when(userDetails.getUsername()).thenReturn("testUser");
		when(authentication.getPrincipal()).thenReturn(userDetails);
		when(authentication.getName()).thenReturn("Test User");
		when(userAccountManagement.findByUsername("testUser")).thenReturn(Optional.of(mock(UserAccount.class)));
		when(consumerService.getConsumer("testUser")).thenReturn(mock(Consumer.class));
		doNothing().when(couponService).showCoupon(model);

		String result = transferController.showTransferPage(model);

		assertEquals("customerTransfer", result);
	}

	@Test
	public void redeemCoupon(){
		when(authentication.getName()).thenReturn("testUser");
		List<Coupon> coupons = new ArrayList<>();
		Coupon validCoupon = new Coupon();
		validCoupon.setRedeemed(false);
		coupons.add(validCoupon);
		when(couponService.getCoupon("validCouponCode")).thenReturn(coupons);

		String redeemCoupon = transferController.redeemCoupon("validCouponCode", model);

		assertEquals("redirect:/customerTransfer", redeemCoupon);
	}
}
