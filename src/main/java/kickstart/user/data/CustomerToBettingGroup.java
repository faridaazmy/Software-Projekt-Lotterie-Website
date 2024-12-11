package kickstart.user.data;

import jakarta.persistence.*;
import kickstart.bank.CompanyAccountService;
import kickstart.bank.Transfer;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@Getter
@Setter
@IdClass(CustomerBettingGroupID.class)
/**
 * Beziehung zwischen einem Customer und einer BettingGroup
 */
public class CustomerToBettingGroup {

	@Id
	@ManyToOne
	@JoinColumn(name="customer_id", referencedColumnName = "id")
	private Customer customer;
	@Id
	@ManyToOne
	@JoinColumn(name="bettingGroup_id", referencedColumnName = "id")
	private BettingGroup bettingGroup;
	/**
	 * Anzahl Warnungen, die der User erhalten hat, wenn sein Konto für eine Zahlung nicht gedeckt war.Bei warnings=10 wird er aus der BettingGroup entfernt
	 */
	private int warnings = 0;
	/**
	 * Passwort, das ein Customer nutzen kann um mit einem Multiplikator zu spielen.
	 */
	private String memberPassword;
	/**
	 * Prüft ob der Customer bereits aus der Gruppe entfernt wurde. Falls true, kann er der Gruppe nicht erneut beitreten
	 */
	private boolean wasKicked;


	public CustomerToBettingGroup(Customer customer, BettingGroup bettingGroup) {
		this.memberPassword = ""+((int)(Math.random() * 8032 + 1000));
		this.customer = customer;
		this.bettingGroup = bettingGroup;
		wasKicked = false;
	}

	/**
	 * Erhöt die warnings um 1
	 * Wenn warnings 10 erreicht, wird der Customer aus der Gruppe entfernt
	 */
	public void warnMember(){
		this.warnings++;
		Transfer transfer = new Transfer(customer, "Warnung der Wettgemeinscahft", LocalDateTime.now(), -2);
		if (this.warnings>=10){
			this.removeMember();
		}
	}

	/**
	 * Entfernt den Customer aus der Gruppe
	 */

	public void removeMember(){
		this.wasKicked = true;
	}

}


