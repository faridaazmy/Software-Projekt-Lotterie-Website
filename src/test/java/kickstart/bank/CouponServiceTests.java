package kickstart.bank;

import kickstart.bank.data.Coupon;
import kickstart.bank.data.Transfer;
import kickstart.bank.repository.CouponRepository;
import kickstart.bank.service.CompanyAccountService;
import kickstart.bank.service.CouponService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import kickstart.user.data.Consumer;
import kickstart.user.service.ConsumerService;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;

import java.util.List;


public class CouponServiceTests {
	@Mock
	private CouponRepository couponRepository;

	@Mock
	private CompanyAccountService companyAccountService;

	@Mock
	private ConsumerService consumerService;

	@Mock
	private Model model;

	@InjectMocks
	private CouponService couponService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	public void createCoupon() {
		String code = "TEST123";
		double value = 50.0;
		boolean redeemed = false;

		couponService.createCoupon(code, value, redeemed);

		verify(couponRepository).save(any(Coupon.class));
	}

	@Test
	public void showCoupon() {
		Coupon unredeemedCoupon = new Coupon("UNREDEEMED", 100.0, false);
		when(couponRepository.findAll()).thenReturn(List.of(unredeemedCoupon));

		couponService.showCoupon(model);

		verify(model).addAttribute("unredeemedCoupon", "UNREDEEMED");
	}

	@Test
	public void oneTimeCode() {
		String code = "WELCOME";
		String consumerUsername = "testUser";
		Coupon coupon = new Coupon(code, 50.0, false);
		List<Coupon> coupons = List.of(coupon);
		Consumer consumer = mock(Consumer.class);
		when(couponRepository.findByCode(code)).thenReturn(coupons);
		when(consumerService.getConsumer(consumerUsername)).thenReturn(consumer);

		String redeemCoupon = couponService.oneTimeCode(consumerUsername, model, code);

		assertEquals("redirect:/customerTransfer", redeemCoupon);
		verify(companyAccountService).save(any(Transfer.class));
		verify(couponRepository).save(coupon);
		verify(consumerService).saveConsumer(consumer);
	}
}
