package kickstart.user.data;

import lombok.Getter;


@Getter
public abstract class Consumer extends RegisteredUser {
	private double balance;
	private double payoutAmount;

	public Consumer(){
		super();
	}

	public Consumer(String username, String password, String email) {
		super(username, password, email);
		this.balance = 0.0;
		this.payoutAmount = 0.0;

	}



	public void deposit(double balance) {
		this.balance += balance;
	}

	public void withdraw(double balance) {
		//payoutAmount = balance;
		this.balance -=balance;
	}
}

