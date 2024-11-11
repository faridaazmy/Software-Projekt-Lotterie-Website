package kickstart.user;

import lombok.Getter;

public abstract class Consumer extends RegisteredUser{
	@Getter
	private double balance;
	@Getter
	private double payoutAmount;

	public Consumer(String username, String password, String email) {
		super(username, password, email);
		this.balance = 0.0;
		this.payoutAmount = 0.0;

	}

	public void submitTip() {

	}

	public void editTip() {

	}

	public double getDeposit() {

		return 0.0;
	}

	public void addAccount() {

	}

	public void removeAccount() {

	}

	public void deposit() {

	}

	public void withdraw() {

	}
}

