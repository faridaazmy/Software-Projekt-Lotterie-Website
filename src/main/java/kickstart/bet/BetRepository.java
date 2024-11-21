package kickstart.bet;

import org.javamoney.moneta.Money;
import org.json.*;

import org.salespointframework.catalog.Catalog;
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
import java.util.stream.Collectors;
import java.io.FileReader;



public interface BetRepository extends Catalog<Bet> {

	@Override
	Streamable<Bet> findAll(Sort sort);
	/*
	public void addLotto(Lotto lotto) {
		lottos.add(lotto);
	}

	public void createLottos(){
		if (lottos.size()==0) {
			lottos.add(new Lotto(Money.of(10,"EUR"),Money.of(10000,"EUR"),"lotto1", LocalDateTime.now().plusDays(7)));
		}
	}

	public List<Lotto> getLotto(){
		createLottos();
		return lottos;
	}

	public void addBet(Bet bet){
		bets.add(bet);
	}

	public List<Bet> filterBetsByString (String searchString) {
		if (bets == null || searchString == null || searchString.isEmpty()) {
			return List.of(); // Return empty list if input is null or search string is empty
		}
		List<SoccerBet> sport = new ArrayList<>();
		for (Bet bet : bets) {
			if(bet instanceof SoccerBet){
				sport.add((SoccerBet) bet);
			}
		}
		return sport.stream()
			.filter(bet -> bet.getSportKey().contains(searchString) ||
				bet.getDate().contains(searchString) ||
					bet.getID().contains(searchString)
			).collect(Collectors.toList());
	}

	public void removeBet(Bet bet){
		bets.remove(bet);
	}

	public List<Bet> getBets(){
		return bets;
	}

	public void updateBet() throws IOException {
		getSoccerBets();


	}

	public JSONArray stream(URL url) throws IOException {
		try (InputStream input = url.openStream()) {
			InputStreamReader isr = new InputStreamReader(input);
			BufferedReader reader = new BufferedReader(isr);
			StringBuilder json = new StringBuilder();
			String line;
			while ((line = reader.readLine()) != null) {
				json.append(line);
			}

			// Convert the JSON string to a JSONArray and return it
			return new JSONArray(json.toString());
		}
	}

}
