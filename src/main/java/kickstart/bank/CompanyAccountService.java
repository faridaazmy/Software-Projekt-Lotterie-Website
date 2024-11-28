package kickstart.bank;

import org.salespointframework.useraccount.UserAccount;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyAccountService {
	private final CompanyAccountRepository companyAccountRepository;

	public CompanyAccountService(CompanyAccountRepository companyAccountRepository) {
		this.companyAccountRepository = companyAccountRepository;
	}

	public Transfer save(Transfer transfer) {
		return companyAccountRepository.save(transfer);
	}

	public List<Transfer> findAll() {
		return companyAccountRepository.findAll();
	}

	public List<Transfer> findBySender(UserAccount sender) {
		return companyAccountRepository.findBySender(sender);
	}

	public double balanceOfSender(UserAccount sender) {
		List<Transfer> transfers = findBySender(sender);
		double balance = 0;

		for (Transfer transfer : transfers) {
			balance += transfer.getAmount();
		}
		return balance;
	}


	public double balance(){
		double balance = 0;
		for (Transfer transfer : findAll()) {
			balance += transfer.getAmount();
		}
		return balance;
	}



}