package kickstart.user.data;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.salespointframework.useraccount.UserAccount;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.Map;

@NoArgsConstructor
@Entity
/**
 * Einzelner Kunde. Kann Wetten abgeben und Teil einer Gewinngemeinschaft sein.
 */
public class Customer extends Consumer {

	@Getter
	@OneToMany
	/**
	 * Liste aller Wettgemeinscahften, in dem der Customer Mitglied ist.
	 */
	private Set<CustomerToBettingGroup> groups = new HashSet<>();
	@OneToMany
	private Set<CustomerToBettingGroup> groupsKickedFrom = new HashSet<>();

	/**
	 * Constructor
	 */
	public Customer(UserAccount userAccount) {
		super(userAccount);

	}


	/**
	 * Methode zum beitreten einer Wettgemeinscahft
	 * @param cbg Wettgemeinschaft, der beigetreten werden soll
	 */


	public void addBettingGroup(CustomerToBettingGroup cbg) {
			if(this.groups == null) {
				this.groups = new HashSet<>();}
			if(!groupsKickedFrom.contains(cbg)) {
				groups.add(cbg);}
		}

	/**
	 * Methode um aus einer Wettgemeinschaft auszutreten
	 * @param cbg Wettgemeinschaft aus der ausgetreten werden soll
	 */
	public void removeBettingGroup(CustomerToBettingGroup cbg) {
		if(this.groups == null) {
			this.groups = new HashSet<>();}
		groups.remove(cbg);
		if(cbg.isWasKicked()) {
			groupsKickedFrom.add(cbg);
		groupsKickedFrom.addAll(groups);
		groups.clear();
		}
	}

	/**
	 * Methode um Einsatz für eine Gruppe zu ändern
	 * @param group Gruppe, für die der Einsatz geändert wird
	 * @param newPortion Einsatz, der gesetzt werden soll
	 */
	public void changeGroupPortion(BettingGroup group, double newPortion) {

	}




}


