package kickstart.bank.service;

import jakarta.transaction.Transactional;
import kickstart.bank.data.Coupon;
import kickstart.bank.repository.CouponRepository;
import kickstart.bank.data.Transfer;
import kickstart.bank.data.Type;
import kickstart.user.data.Consumer;
import kickstart.user.service.ConsumerService;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CouponService {
	private final CouponRepository couponRepository;
	private final CompanyAccountService companyAccountService;
	private final ConsumerService consumerService;

	public CouponService(CouponRepository couponRepository, CompanyAccountService companyAccountService, ConsumerService consumerService) {
		this.couponRepository = couponRepository;
		this.companyAccountService = companyAccountService;
		this.consumerService = consumerService;
	}

	@Transactional
	public void createCoupon(String code, double value, boolean redeemed) {
		Coupon coupon = new Coupon(code, value, redeemed);
		couponRepository.save(coupon);
	}

	public Optional<Coupon> getUnredeemedCoupons(){
		List<Coupon> coupons = couponRepository.findAll();
			return coupons.stream().filter(coupon -> !coupon.isRedeemed()).findFirst();

	}

	public void showCoupon(Model model){
		Optional<Coupon> unredeemedCoupons = getUnredeemedCoupons();
		if(unredeemedCoupons.isPresent()){
			String couponCode = unredeemedCoupons.get().getCode();
			System.out.println("Coupon code: " + couponCode);
			model.addAttribute("unredeemedCoupon", couponCode);
		}
		else{
			model.addAttribute("unredeemedCoupon", null);
		}
	}


	//return boolean is if the balance of the sender + the new transfer is bigger than zero
	public boolean save(Coupon coupon) {

		if (coupon.getValue() < 0){
			return false;
		}

		couponRepository.save(coupon);
		return true;
	}

	public List<Coupon> getCoupon(String code) {
		return couponRepository.findByCode(code);
	}


	@Transactional
	public String oneTimeCode(String consumerUsername, Model model, String code){
		List<Coupon> coupons = couponRepository.findByCode(code);

		if (coupons.isEmpty()) {
			model.addAttribute("error", "Invalid coupon code.");
			return "error";
		}

		Coupon coupon = coupons.get(0);
		if (coupon.isRedeemed()) {
			model.addAttribute("error", "This coupon has already been redeemed.");
			return "error";
		}
		Consumer sender = consumerService.getConsumer(consumerUsername);
		Transfer giftCard = new Transfer(sender, Type.GIFT_CARD, LocalDateTime.now(), coupon.getValue());
		sender.getTransfers().add(giftCard);
		coupon.setRedeemed(true);
		companyAccountService.save(giftCard);
		couponRepository.save(coupon);
		consumerService.saveConsumer(sender);
		return "redirect:/customerTransfer";
	}

}
