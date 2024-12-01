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


@Repository
public interface BetRepository extends Catalog<Bet> {

	static final Sort DEFAULT_SORT = Sort.sort(Bet.class).by(Bet::getId).descending();

	List<Bet> getBetsByCategories(Set<String> categories);

	List<Bet> id(Product.ProductIdentifier id);

	SoccerBet findBetById(Product.ProductIdentifier id);

	//List<Bet> findByObject(Bet bet);

	//Streamable<Bet> findByType(Bet bet, Sort sort);

}
