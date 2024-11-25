package kickstart.bet;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.javamoney.moneta.Money;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.*;
import java.net.URL;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
@RequiredArgsConstructor
@Service
public class BetService {

	private final BetRepository betRepository;
	private boolean isExec = false;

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

	public void initSoccerBets() throws IOException {
		//URL bundesliga_1 = new URL("https://api.the-odds-api.com/v4/sports/soccer_germany_bundesliga/odds?markets=h2h&bookmakers=onexbet&apiKey=09448b0b2e8e24a18c9843f8c12d4689&regions=eu");
		//URL bundesliga_2 = new URL("https://api.the-odds-api.com/v4/sports/soccer_germany_bundesliga2/odds?markets=h2h&bookmakers=onexbet&apiKey=09448b0b2e8e24a18c9843f8c12d4689&regions=eu");
		//JSONArray bl1Data = stream(bundesliga_1);
		//JSONArray bl2Data = stream(bundesliga_2);

		String bl1DataPath = "src/main/java/kickstart/bet/bundesliga.txt";
		String bl1DataString = readFile(bl1DataPath);
		JSONArray bl1Data = new JSONArray(bl1DataString);
		String bl2DataPath = "src/main/java/kickstart/bet/bundesliga2.txt";
		String bl2DataString = readFile(bl2DataPath);
		JSONArray bl2Data = new JSONArray(bl2DataString);
		createSoccerBets(bl1Data);
		createSoccerBets(bl2Data);
	}

	private void createSoccerBets(JSONArray data){
		for (int element = 0; element < data.length(); element++) {
			JSONObject match = data.getJSONObject(element);
			String id = match.getString("id");
			String sportKey = match.getString("sport_key");
			String sportTitle = match.getString("sport_title");
			String homeTeam = match.getString("home_team");
			String awayTeam = match.getString("away_team");
			String commence_time = match.getString("commence_time");
			Date date = Date.from(Instant.parse(commence_time));

			JSONArray bookmakers = match.getJSONArray("bookmakers");

			for (int i = 0; i < bookmakers.length(); i++) {
				JSONObject bookmaker = bookmakers.getJSONObject(i);
				String bookmakerKey = bookmaker.getString("key");
				String title = bookmaker.getString("title");
				String lastUpdate = bookmaker.getString("last_update");

				JSONArray markets = bookmaker.getJSONArray("markets");
				for (int j = 0; j < markets.length(); j++) {
					JSONObject market = markets.getJSONObject(j);
					String marketKey = market.getString("key");

					JSONArray outcomes = market.getJSONArray("outcomes");
					double homeTeamPrice = outcomes.getJSONObject(1).getDouble("price");
					double awayTeamPrice = outcomes.getJSONObject(0).getDouble("price");
					double drawPrice = outcomes.getJSONObject(2).getDouble("price");
					SoccerBet new_element= new SoccerBet(id,homeTeam,awayTeam,homeTeamPrice,awayTeamPrice,drawPrice,commence_time,sportKey);
					//this.addBet(new_element);
					this.betRepository.save(new_element);
				}
			}
		}
	}
	private static String readFile(String filePath) throws IOException {
		StringBuilder content = new StringBuilder();
		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
			String line;
			while ((line = reader.readLine()) != null) {
				content.append(line).append("\n");
			}
		}
		return content.toString();
	}

	public void createLottos(){
		List<Bet> lottos = betRepository.findAll().toList();//weiß nicht was (List<Bet>) macht
		if (lottos.isEmpty()) {
			betRepository.save(new Lotto(Money.of(10,"EUR"),Money.of(10000,"EUR"),"lotto1", LocalDateTime.now().plusDays(7)));
		}
	}

	public List<Bet> getSoccerBets(){
		return betRepository.findAll().toList();
	}

	/*

	public void addLotto(Lotto lotto) {
		lottos.add(lotto);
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

	}
	 */

}
