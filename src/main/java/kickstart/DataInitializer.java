package kickstart;

import kickstart.bank.CouponService;
import kickstart.user.data.Role;
import kickstart.user.data.UserForm;
import kickstart.user.service.BettingGroupService;
import kickstart.user.service.ConsumerService;
import kickstart.user.service.CustomerService;
import kickstart.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.salespointframework.useraccount.UserAccount;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;

@RequiredArgsConstructor
@Component
public class DataInitializer implements ApplicationRunner {

	private final UserService userService;
	private final ConsumerService consumerService;
	private final BettingGroupService bettingGroupService;
	private final CustomerService customerService;
	private final CouponService couponService;

	public void run(ApplicationArguments args){
		UserAccount a = userService.createUser(new UserForm("a", "a", "a", Role.CUSTOMER));
		customerService.createCustomer(a);
		UserAccount b = userService.createUser(new UserForm("b", "b", "b", Role.CUSTOMER));
		customerService.createCustomer(b);
		UserAccount c = userService.createUser(new UserForm("c", "c", "c", Role.BETTING_GROUP));
		bettingGroupService.createBettingGroup(c);
		UserAccount d = userService.createUser(new UserForm("d", "d", "d", Role.BETTING_GROUP));
		bettingGroupService.createBettingGroup(d);
		UserAccount e = userService.createUser(new UserForm("e", "e", "e", Role.ADMIN));
		customerService.createCustomer(e);
		UserAccount f = userService.createUser(new UserForm("f", "f", "f", Role.EMPLOYEE));
		customerService.createCustomer(f);

		couponService.createCoupon("WELCOME10",10.0, false);
		couponService.createCoupon("WELCOME20",20.0, false);
		couponService.createCoupon("FREE30",30.0, false);
	}
}

