package kickstart.bet.repository;

import kickstart.bet.Bet;
import kickstart.bet.SoccerBet;
import org.salespointframework.catalog.Catalog;
import org.salespointframework.catalog.Product;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

/**
 * Das `BetRepository` ist ein Repository-Interface zur Verwaltung und Abfrage von `Bet`-Objekten.
 * Es erweitert das `Catalog`-Interface, das grundlegende Funktionalitäten für Kataloge von Produkten bereitstellt.
 *
 * <p>
 * Zu den spezifischen Funktionen gehören Methoden zum Abrufen von Wetten basierend auf Kategorien,
 * der Produkt-ID und anderen Attributen.
 * </p>
 *
 * @author Marlon
 * @version 1.0
 */
@Repository
public interface BetRepository extends Catalog<Bet> {
	/**
	 * Standard-Sortierreihenfolge für die Wetten: absteigend nach der ID.
	 */
	Sort DEFAULT_SORT = Sort.sort(Bet.class).by(Bet::getId).descending();
	/**
	 * Ruft eine Liste von Wetten basierend auf den angegebenen Kategorien ab.
	 *
	 * @param categories Die Kategorien, nach denen gefiltert werden soll.
	 * @return Eine Liste von Wetten, die zu den angegebenen Kategorien gehören.
	 */
	List<Bet> getBetsByCategories(Set<String> categories);
	/**
	 * Ruft eine Liste von Wetten basierend auf einer Produkt-ID ab.
	 *
	 * @param id Die Produkt-ID, nach der gesucht werden soll.
	 * @return Eine Liste von Wetten mit der angegebenen ID.
	 */
	List<Bet> id(Product.ProductIdentifier id);
	/**
	 * Findet eine spezifische Fußballwette basierend auf ihrer Produkt-ID.
	 *
	 * @param id Die Produkt-ID der Wette.
	 * @return Die gefundene `SoccerBet`, falls vorhanden.
	 */
	SoccerBet findBetById(Product.ProductIdentifier id);

}
