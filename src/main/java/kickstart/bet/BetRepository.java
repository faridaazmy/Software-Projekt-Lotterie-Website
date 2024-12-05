package kickstart.bet;

import org.javamoney.moneta.Money;
import org.jmolecules.ddd.annotation.Repository;
import org.json.*;

import org.salespointframework.catalog.Catalog;
import org.salespointframework.catalog.Product;
import org.springframework.data.domain.Sort;
import org.springframework.data.util.Streamable;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.io.FileReader;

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
	static final Sort DEFAULT_SORT = Sort.sort(Bet.class).by(Bet::getId).descending();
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

	//List<Bet> findByObject(Bet bet);

	//Streamable<Bet> findByType(Bet bet, Sort sort);

}
