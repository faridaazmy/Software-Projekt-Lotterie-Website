package kickstart.bank.service;

import kickstart.bank.repository.CompanyAccountRepository;
import kickstart.bank.data.Transfer;
import kickstart.bank.data.Type;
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
		if(sender == null) throw new IllegalArgumentException("sender can't be empty");
		if(amount < 0) throw new IllegalArgumentException("amount can't be negative");
		if(date == null) throw new IllegalArgumentException("date can't be empty");

		Transfer transfer = new Transfer(sender, Type.WITHDRAWAL, date, amount * -1);
		return save(transfer);
	}

	public boolean withdrawal(Consumer sender, double amount) {
		if(sender == null) throw new IllegalArgumentException("sender can't be empty");
		if(amount < 0) throw new IllegalArgumentException("amount can't be negative");

		Transfer transfer = new Transfer(sender, Type.WITHDRAWAL, LocalDateTime.now(), amount * -1);
		return save(transfer);
	}

	public boolean deposit(Consumer sender, double amount, LocalDateTime date) {
		if(sender == null) throw new IllegalArgumentException("sender can't be empty");
		if(amount < 0) throw new IllegalArgumentException("amount can't be negative");
		if(date == null) throw new IllegalArgumentException("date can't be empty");

		Transfer transfer = new Transfer(sender, Type.DEPOSIT, date, amount);
		return save(transfer);
	}

	public boolean deposit(Consumer sender, double amount) {
		if(sender == null) throw new IllegalArgumentException("sender can't be empty");
		if(amount < 0) throw new IllegalArgumentException("amount can't be negative");

		Transfer transfer = new Transfer(sender, Type.DEPOSIT, LocalDateTime.now(), amount);
		return save(transfer);
	}

	public boolean pay(Consumer sender, double amount) {
		if(sender == null) throw new IllegalArgumentException("sender can't be empty");
		if(amount < 0) throw new IllegalArgumentException("amount can't be negative");

		Transfer transfer = new Transfer(sender, Type.BET_DEPOSIT, LocalDateTime.now(), amount * -1);
		return save(transfer);
	}

	public boolean payOut(Consumer sender, double amount) {
		if(sender == null) throw new IllegalArgumentException("sender can't be empty");
		if(amount < 0) throw new IllegalArgumentException("amount can't be negative");

		Transfer transfer = new Transfer(sender, Type.BET_WITHDRAWAL, LocalDateTime.now(), amount * -1);
		return save(transfer);
	}


}