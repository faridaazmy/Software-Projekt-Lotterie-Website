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


	//return boolean is if the balance of the sender + the new transfer is bigger than zero
	public boolean save(Transfer transfer) {

		 double potentialBalance = transfer.getAmount() + balanceOfSender(transfer.getSender());

		 if (potentialBalance < 0){
			 return false;
		 }

		companyAccountRepository.save(transfer);
		 return true;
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

	public boolean withdrawal(Consumer sender, double amount, LocalDateTime date) {
		if(sender == null || amount <= 0 || date == null ) throw new IllegalArgumentException();

		Transfer transfer = new Transfer(sender, Type.WITHDRAWAL, date, amount * -1);
		return save(transfer);
	}

	public boolean withdrawal(Consumer sender, double amount) {
		if(sender == null || amount <= 0) throw new IllegalArgumentException();

		Transfer transfer = new Transfer(sender, Type.WITHDRAWAL, LocalDateTime.now(), amount * -1);
		return save(transfer);
	}

	public boolean deposit(Consumer sender, double amount, LocalDateTime date) {
		if(sender == null || amount <= 0 || date == null ) throw new IllegalArgumentException();

		Transfer transfer = new Transfer(sender, Type.DEPOSIT, date, amount);
		return save(transfer);
	}

	public boolean deposit(Consumer sender, double amount) {
		if(sender == null || amount <= 0) throw new IllegalArgumentException();

		Transfer transfer = new Transfer(sender, Type.DEPOSIT, LocalDateTime.now(), amount);
		return save(transfer);
	}


}