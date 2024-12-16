package kickstart.bank;

import kickstart.user.data.Consumer;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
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

	public List<Transfer> findBySender(Consumer sender) {

			return companyAccountRepository.findBySender(sender);

	}

	public double balanceOfSender(Consumer sender) {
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

	public Transfer withdrawal(Consumer sender, double amount, LocalDateTime date) {
		Transfer transfer = new Transfer(sender, Type.WITHDRAWAL, date, amount * -1);
		return save(transfer);
	}

	public Transfer withdrawal(Consumer sender, double amount) {
		Transfer transfer = new Transfer(sender, Type.WITHDRAWAL, LocalDateTime.now(), amount * -1);
		return save(transfer);
	}

	public Transfer deposit(Consumer sender, double amount, LocalDateTime date) {
		Transfer transfer = new Transfer(sender, Type.DEPOSIT, date, amount);
		return save(transfer);
	}

	public Transfer deposit(Consumer sender, double amount) {
		Transfer transfer = new Transfer(sender, Type.DEPOSIT, LocalDateTime.now(), amount);
		return save(transfer);
	}


}