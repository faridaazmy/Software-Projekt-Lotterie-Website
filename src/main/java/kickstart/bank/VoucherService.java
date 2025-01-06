package kickstart.bank;

import kickstart.user.data.Consumer;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class VoucherService {
	private final VoucherRepository voucherRepository;
	private final CompanyAccountService companyAccountService;

	public VoucherService(VoucherRepository voucherRepository, CompanyAccountService companyAccountService) {
		this.voucherRepository = voucherRepository;
		this.companyAccountService = companyAccountService;
	}

	//return boolean is if the balance of the sender + the new transfer is bigger than zero
	public boolean save(Voucher voucher) {

		if (voucher.getAmount() < 0){
			return false;
		}

		voucherRepository.save(voucher);
		return true;
	}



	//this is for one time use vouchers
	public boolean oneTimeCode(Consumer sender, int id){
		boolean result = multipleUseCode(sender, id);
		if (result) {
			Voucher voucher = voucherRepository.findById(id).get();
			voucherRepository.delete(voucher);
			return true;
		}
		return false;
	}

	public boolean oneTimeCode(Consumer sender, String name){
		boolean result = multipleUseCode(sender, name);
		if (result) {
			Voucher voucher = voucherRepository.findByName(name).get();
			voucherRepository.delete(voucher);
			return true;
		}
		return false;
	}

	//this is for multiple use vouchers
	public boolean multipleUseCode(Consumer sender, int id ){

		if(voucherRepository.findById(id).isEmpty()){
			return false;
		}

		Voucher voucher = voucherRepository.findById(id).get();

		Transfer transfer = new Transfer(sender, Type.GIFT_CARD, LocalDateTime.now(), voucher.getAmount());

		return companyAccountService.save(transfer);

	}

	public boolean multipleUseCode(Consumer sender, String name ){

		if(voucherRepository.findByName(name).isEmpty()){
			return false;
		};

		Voucher voucher = voucherRepository.findByName(name).get();

		Transfer transfer = new Transfer(sender, Type.GIFT_CARD, LocalDateTime.now(), voucher.getAmount());

		return companyAccountService.save(transfer);

	}

}
