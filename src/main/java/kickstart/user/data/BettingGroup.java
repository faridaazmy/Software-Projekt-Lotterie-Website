package kickstart.user.data;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.salespointframework.useraccount.UserAccount;

import java.util.HashSet;
import java.util.Set;

@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Entity
public class BettingGroup extends Consumer {

	@OneToMany
	@EqualsAndHashCode.Exclude
	/**
	 * Speichert alle Customer, die in der BettingGroup sind.
	 */
	private Set<CustomerToBettingGroup> members = new HashSet<>();

	public BettingGroup(UserAccount userAccount) {
		super(userAccount);
	}

	/**
	 * Gibt alle Mitglieder der Gruppe zurück
	 * @return members - Customer die in der BettingGroup sind.
	 */
	public Set<CustomerToBettingGroup> getMembers(){
		return members == null ? new HashSet<>() : members;
	}

	/**
	 * Fügt Customer der BettingGroup hinzu
	 * @param member CustomerToBettingGroup, die gespeichert werdebn soll
	 */
	public void addMember(CustomerToBettingGroup member) {
		if(members == null) {
			members = new HashSet<>();
		}
		members.add(member);
	}

	/**
	 * Erstellt memberPasswort für einen Customer (memberPasswort wird in CustomerToBettingGroup gespeichert)
	 */
	public void distributeMemberPassword() {

	}

	/**
	 * Sendet Warnung an einen Customer. Erhöt warnings Attribut in CustomerToBettingGroup
	 * @param customerToWarn Customer, der gewarnt werden soll
	 */
	public void warnMember(Customer customerToWarn) {
		for (CustomerToBettingGroup customerToBettingGroup : members) {
			if (customerToBettingGroup.getCustomer().getID().equals(customerToWarn.getID())) {
				customerToBettingGroup.warnMember();
				if (customerToBettingGroup.isWasKicked()== true){
					customerToBettingGroup.getCustomer().removeBettingGroup(customerToBettingGroup);
					members.remove(customerToBettingGroup);
				}
				break;
			}
		}
	}

	/**
	 * Entfernt Customer aus der BettingGroup. Setzt "waskciked" Attribut in CustomerToBettingGroup auf true
	 * @param customerToRemove Customer, der entfernt werden soll.
	 */
	public void removeMember(Customer customerToRemove) {
		for (CustomerToBettingGroup customerToBettingGroup : members) {
			if (customerToBettingGroup.getCustomer().getID().equals(customerToRemove.getID())) {
				customerToBettingGroup.removeMember();
				break;
			}
		}
	}
}

