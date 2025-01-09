package kickstart.bank;

import jakarta.transaction.Transactional;
import kickstart.user.data.Consumer;
import kickstart.user.service.ConsumerService;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.time.LocalDateTime;
import java.util.ArrayList;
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

	public void createCoupon(String code, double value) {
		Coupon coupon = new Coupon(code, value);
		couponRepository.save(coupon);
	}
	//return boolean is if the balance of the sender + the new transfer is bigger than zero
	public boolean save(Coupon coupon) {

		if (coupon.getValue() < 0){
			return false;
		}

		couponRepository.save(coupon);
		return true;
	}

	public Optional<Coupon> getCoupon(String code) {
		return couponRepository.findByCode(code);
	}



	//this is for one time use vouchers
	public boolean oneTimeCode(Consumer sender, int id){
		boolean result = multipleUseCode(sender, id);
		if (result) {
			Coupon coupon = couponRepository.findById(id).get();
			couponRepository.delete(coupon);
			return true;
		}
		return false;
	}

	@Transactional
	public String oneTimeCode(String consumerUsername, Model model, String code){
		Optional<Coupon> optionalCoupon = couponRepository.findByCode(code);

		if (optionalCoupon.isEmpty()) {
			model.addAttribute("error", "Invalid coupon code.");
			return "error";
		}

		Coupon coupon = optionalCoupon.get();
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

	//this is for multiple use vouchers
	public boolean multipleUseCode(Consumer sender, int id ){

		if(couponRepository.findById(id).isEmpty()){
			return false;
		}

		Coupon voucher = couponRepository.findById(id).get();

		Transfer transfer = new Transfer(sender, Type.GIFT_CARD, LocalDateTime.now(), voucher.getValue());

		return companyAccountService.save(transfer);

	}

	public boolean multipleUseCode(String code, String consumerUsername){

		if(couponRepository.findByCode(code).isEmpty()){
			return false;
		}

		Coupon coupon = couponRepository.findByCode(code).get();
		Consumer sender = consumerService.getConsumer(consumerUsername);
		Transfer transfer = new Transfer(sender, Type.GIFT_CARD, LocalDateTime.now(), coupon.getValue());

		return companyAccountService.save(transfer);

	}

//	public void CouponsTable(Model model, String code) {
//		// c. Coupons Table Display:
//		List<Coupon> coupons = couponRepository.findAll();
//		model.addAttribute("couponsArray", coupons);
//	}

	public List<Coupon> getAllCoupons() {
		return couponRepository.findAll(); // Retrieve all coupons from the database
	}

}
