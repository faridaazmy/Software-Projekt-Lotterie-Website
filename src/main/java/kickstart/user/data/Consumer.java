package kickstart.user.data;

import jakarta.persistence.*;
import kickstart.bank.Transfer;
import kickstart.bet.UBet;
import kickstart.bet.UBetService;
import kickstart.bet.USoccerBet;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.salespointframework.useraccount.UserAccount;
import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Inheritance(strategy = InheritanceType.JOINED)
@Entity
/**
 *Abstrakte Klasse für alle Benutzer Accounts. Umfasst Customer und BettingGroups
 */
public abstract class Consumer {
	/**
	 *Kontostand
	 */
	@Setter
	private double balance = 0;
	/**
	 * * Betrag der ausgezahlt werden soll
	 */
	private double payoutAmount = 0.0;

	@OneToMany
	private List<Transfer> transfers;

	@OneToMany(cascade = CascadeType.MERGE, fetch = FetchType.EAGER)
	private List<UBet> bets;

	@Id
	@GeneratedValue
	/**
	 *
	 */
	private Long ID;

	@Setter
	@OneToOne
	private UserAccount userAccount;

	// @OneToMany
	// private List<USoccerBet> bets;

	/**
	 * Constructor. Erstellt einen konkreten Consumer
	 * @param userAccount userAccount aus Salespoint
	 */
	public Consumer(UserAccount userAccount) {
		this.userAccount = userAccount;
	}

	/**
	 * Zahlt einen Betrag aufs Konto ein. balance wird um den Betrag gesteigert.
	 * @param balance Betrag der eingezahlt werden soll
	 */
	public void deposit(double balance) {
		this.balance += balance;
	}

	/**
	 * Zahlt einen Betrag aus dem Konto aus. balance wird um den Betrag gesenkt
	 * @param balance Betrag der ausgezahlt werden soll
	 */
	public void withdraw(double balance) {
		//payoutAmount = balance;
		this.balance -=balance;
	}

	public void updateBets(List<UBet> bets) {
		for (UBet bet : bets) {
			System.out.println(bet.getTitle());
		}
		this.bets = bets;
	}
}

