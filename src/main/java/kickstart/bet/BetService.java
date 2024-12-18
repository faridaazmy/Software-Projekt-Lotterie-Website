package kickstart.bet;

import kickstart.bank.CompanyAccountService;
import kickstart.bet.repository.BetRepository;
import kickstart.bet.repository.SoccerBetResultRepo;
import kickstart.bet.repository.USoccerBetRepo;
import kickstart.user.service.ConsumerService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

import java.io.*;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Der BetService verwaltet Wetten und bietet Funktionalitäten zum Abrufen, Verarbeiten und Speichern von Sportwetten-Daten.
 * Die Klasse verwendet ein BetRepository für die Datenpersistenz und stellt mehrere Methoden zur Verfügung,
 * um Wetten zu initialisieren, hinzuzufügen und abzurufen.
 * <p>
 * Abhängigkeiten:
 * - `BetRepository` zur Verwaltung der gespeicherten Wetten.
 * - Datenmodelle wie `SoccerBet`, `USoccerBet` und `Lotto`.
 * </p>
 *
 * @author Marlon
 * @version 1.0
 */

@RequiredArgsConstructor
@Getter
@Service
public class BetService {

	/**
	 * Repository zur Speicherung und Abfrage von Wetten.
	 */
	private final BetRepository betRepository;
	private final SoccerBetResultRepo soccerBetResultRepository;
	private final USoccerBetRepo uSoccerBetRepository;
	private final CompanyAccountService transferService;
	private final ConsumerService consumerService;

	/**
	 * Liest JSON-Daten aus einem Stream von der angegebenen URL.
	 *
	 * @param url Die URL, von der die JSON-Daten abgerufen werden sollen.
	 * @return Eine JSONArray mit den abgerufenen Daten.
	 * @throws IOException Falls ein Problem beim Lesen der URL auftritt.
	 */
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

	/**
	 * TEMPORÄR: Initialisiert Fußballwetten, indem Daten aus lokalen Dateien geladen und verarbeitet werden.
	 * Initialisiert Fußballwetten, indem JSON-Daten aus einer api verarbeitet werden.
	 *
	 * @throws IOException Falls ein Problem beim Lesen der Dateien auftritt.
	 */
	public void initSoccerBets() throws IOException, JSONException {
		File historyDir = new File("src/main/java/kickstart/bet/history");
		String currentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		String fileName = currentDate + "_bundesliga.txt";
		File file = new File(historyDir, fileName);
		if (!file.exists()) {
			System.out.println("creating Soccerbet-Files");
			URL bundesliga_1 = new URL("https://api.the-odds-api.com/v4/sports/soccer_germany_bundesliga/odds?markets=h2h&bookmakers=onexbet&apiKey=09448b0b2e8e24a18c9843f8c12d4689&regions=eu");
			URL bundesliga_2 = new URL("https://api.the-odds-api.com/v4/sports/soccer_germany_bundesliga2/odds?markets=h2h&bookmakers=onexbet&apiKey=09448b0b2e8e24a18c9843f8c12d4689&regions=eu");
			JSONArray bl1Data = stream(bundesliga_1);
			JSONArray bl2Data = stream(bundesliga_2);
			if (!historyDir.exists()) {
				historyDir.mkdir();
			}
			File file_bl = new File(historyDir, currentDate + "_bundesliga.txt");
			File file_bl2 = new File(historyDir, currentDate + "_bundesliga2.txt");
			try (BufferedWriter writer = new BufferedWriter(new FileWriter(file_bl, StandardCharsets.UTF_8))) {
				writer.write(bl1Data.toString(2)); // Pretty print with indentation
			}

			try (BufferedWriter writer = new BufferedWriter(new FileWriter(file_bl2, StandardCharsets.UTF_8))) {
				writer.write(bl2Data.toString(2)); // Pretty print with indentation
			}
			System.out.println("Data successfully written to " + file.getAbsolutePath());
		} else {
			System.out.println("Soccerbet-Files already exist. No new data written.");
		}
		System.out.println("Soccerbet-Files read");
		String bl1DataPath = "src/main/java/kickstart/bet/history/" + currentDate + "_bundesliga.txt";
		JSONArray bl1Data = readFile(bl1DataPath);
		String bl2DataPath = "src/main/java/kickstart/bet/history/" + currentDate + "_bundesliga2.txt";
		JSONArray bl2Data = readFile(bl2DataPath);
		createSoccerBets(bl1Data);
		createSoccerBets(bl2Data);
	}

	public void createLotto(Lotto lotto) {
		this.betRepository.save(lotto);
	}

	/**
	 * Erstellt Fußballwetten basierend auf den übergebenen JSON-Daten.
	 *
	 * @param data Die JSON-Daten, die die Wetten beschreiben.
	 */
	private void createSoccerBets(JSONArray data) {
		for (int element = 0; element < data.length(); element++) {
			JSONObject match = data.getJSONObject(element);
			String id = match.getString("id");
			String sportKey = match.getString("sport_key");
			String homeTeam = match.getString("home_team");
			String awayTeam = match.getString("away_team");
			String commence_time = match.getString("commence_time");

			JSONArray bookmakers = match.getJSONArray("bookmakers");

			for (int i = 0; i < bookmakers.length(); i++) {
				JSONObject bookmaker = bookmakers.getJSONObject(i);

				JSONArray markets = bookmaker.getJSONArray("markets");
				for (int j = 0; j < markets.length(); j++) {
					JSONObject market = markets.getJSONObject(j);
					JSONArray outcomes = market.getJSONArray("outcomes");
					if(outcomes.getJSONObject(0).getString("name").equals(homeTeam)) {
						double homeTeamPrice = outcomes.getJSONObject(0).getDouble("price");
						double awayTeamPrice = outcomes.getJSONObject(1).getDouble("price");
						double drawPrice = outcomes.getJSONObject(2).getDouble("price");
						SoccerBet new_element = new SoccerBet(id, homeTeam, awayTeam, homeTeamPrice, awayTeamPrice, drawPrice, commence_time, sportKey);
						this.betRepository.save(new_element);
					}else{
						double homeTeamPrice = outcomes.getJSONObject(1).getDouble("price");
						double awayTeamPrice = outcomes.getJSONObject(0).getDouble("price");
						double drawPrice = outcomes.getJSONObject(2).getDouble("price");
						SoccerBet new_element = new SoccerBet(id, homeTeam, awayTeam, homeTeamPrice, awayTeamPrice, drawPrice, commence_time, sportKey);
						this.betRepository.save(new_element);

					}

				}
			}
		}
	}

	/**
	 * Liest den Inhalt einer Datei und gibt ihn als String zurück.
	 *
	 * @param filePath Der Pfad zur Datei.
	 * @return Der Inhalt der Datei als String.
	 * @throws IOException Falls ein Problem beim Lesen der Datei auftritt.
	 */
	private static JSONArray readFile(String filePath) throws IOException {
		StringBuilder content = new StringBuilder();
		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
			String line;
			while ((line = reader.readLine()) != null) {
				content.append(line).append("\n");
			}
		}
		// Parse the content as a JSONArray and return it
		return new JSONArray(content.toString());
	}


	public void saveLotto(Lotto lotto) {
		betRepository.save(lotto);
	}

	public List<SoccerBet> findSoccerBets() {
		return betRepository.findAll().stream()
			.filter(bet -> bet instanceof SoccerBet)// Filter SoccerBet instances
			.map(bet -> (SoccerBet) bet)             // Cast Bet to SoccerBet
			.collect(Collectors.toList());
	}

	public void initSoccerBetsResult() throws IOException {
		File historyDir = new File("src/main/java/kickstart/bet/history");
		String currentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		String fileName = currentDate + "_bundesliga_result.txt";
		File file = new File(historyDir, fileName);
		if (!file.exists()) {
			System.out.println("creating SoccerbetResult-Files");
			URL bundesliga_1 = new URL("https://api.the-odds-api.com/v4/sports/soccer_germany_bundesliga/scores?apiKey=09448b0b2e8e24a18c9843f8c12d4689&daysFrom=3&dateFormat=iso");
			URL bundesliga_2 = new URL("https://api.the-odds-api.com/v4/sports/soccer_germany_bundesliga2/scores?apiKey=09448b0b2e8e24a18c9843f8c12d4689&daysFrom=3&dateFormat=iso");
			JSONArray bl1Data = stream(bundesliga_1);
			JSONArray bl2Data = stream(bundesliga_2);
			if (!historyDir.exists()) {
				historyDir.mkdir();
			}
			File file_bl = new File(historyDir, currentDate + "_bundesliga_result.txt");
			File file_bl2 = new File(historyDir, currentDate + "_bundesliga2_result.txt");
			try (BufferedWriter writer = new BufferedWriter(new FileWriter(file_bl, StandardCharsets.UTF_8))) {
				writer.write(bl1Data.toString(2)); // Pretty print with indentation
			}

			try (BufferedWriter writer = new BufferedWriter(new FileWriter(file_bl2, StandardCharsets.UTF_8))) {
				writer.write(bl2Data.toString(2)); // Pretty print with indentation
			}
			System.out.println("Data successfully written to " + file.getAbsolutePath());
		} else {
			System.out.println("SoccerbetResult-Files already exist. No new data written.");
		}
		System.out.println("SoccerbetResult-Files read");
		String bl1DataPath = "src/main/java/kickstart/bet/history/" + currentDate + "_bundesliga_result.txt";
		JSONArray bl1Data = readFile(bl1DataPath);
		String bl2DataPath = "src/main/java/kickstart/bet/history/" + currentDate + "_bundesliga2_result.txt";
		JSONArray bl2Data = readFile(bl2DataPath);
		createSoccerBetsResults(bl1Data);
		createSoccerBetsResults(bl2Data);
	}

	private void createSoccerBetsResults(JSONArray data) {
		for (int element = 0; element < data.length(); element++) {
			JSONObject match = data.getJSONObject(element);
			String id = match.getString("id");
			boolean completed = match.getBoolean("completed");
			if (completed) {
				JSONArray scores = match.getJSONArray("scores");
				int team1Score = scores.getJSONObject(1).getInt("score");
				String team1 = scores.getJSONObject(1).getString("name");
				int team2Score = scores.getJSONObject(0).getInt("score");
				String team2 = scores.getJSONObject(0).getString("name");
				System.out.println(id + " Team1: " + team1 + " " + team1Score + " Team2: " + team2 + " " + team2Score);
				SoccerBetResult result = new SoccerBetResult(id, team1, team2, team1Score, team2Score);
				this.soccerBetResultRepository.save(result);
			}
		}
	}

	public void payOutSoccerBets() {
		System.out.println("payOutSoccerBets");
		List<USoccerBet> uSoccerBets = uSoccerBetRepository.findAll().stream().filter(uSoccerBet -> uSoccerBet.getOriginal().isActive()).toList();
		for(USoccerBet uSoccerBet : uSoccerBets){
			System.out.println("SoccerBet: " + uSoccerBet.getOriginal().getName());
		}
		List<SoccerBetResult> soccerBetResults = soccerBetResultRepository.findAll();
		List<SoccerBet> soccerBets = findSoccerBets();
		for (SoccerBetResult result : soccerBetResults) {
			String jsonID = result.getJsonId();
			int team1Score = result.getTeam1Score();
			int team2Score = result.getTeam2Score();
			int winning = 0;
			if (team1Score == team2Score) {
				winning = 2;
			}
			if (team1Score > team2Score) {
				winning = 1;
			}
			if (team1Score < team2Score) {
				winning = 3;
			}
			for (SoccerBet soccerBet : soccerBets) {
				if (soccerBet.getJsonId().equals(jsonID)) {
					boolean fetch = result.getTeam1().equals(soccerBet.getHomeTeam());
					for (USoccerBet unit : uSoccerBets) {
						if (unit.getJsonId().equals(jsonID)) {
							unit.setTitle(soccerBet.getHomeTeam() + " Vs. " + soccerBet.getAwayTeam() + " Wetteinsatz: " + unit.getMoneyBet() + " You Loss " + team1Score + " | " + team2Score + " Verlust: - " + unit.getMoneyBet());
							int bet = unit.getBet();
							if (bet == winning && bet == 2) {
								transferService.deposit(unit.getConsumer(), unit.getWin());
								unit.setTitle(soccerBet.getHomeTeam() + " Vs. " + soccerBet.getAwayTeam() + " Wetteinsatz: " + unit.getMoneyBet() + " You Won with Draw " + team1Score + " | " + team2Score + " Gewinn: " + unit.getWin());
							}
							if ((bet == 1 && fetch) || (bet == 3 && !fetch)) {
								int tip = 1;
								if (tip == winning) {
									//HomeTeam won
									transferService.deposit(unit.getConsumer(), unit.getWin());
									unit.setTitle(soccerBet.getHomeTeam() + " Vs. " + soccerBet.getAwayTeam() + " Wetteinsatz: " + unit.getMoneyBet() + " You Won with " + soccerBet.getHomeTeam() + " " + team1Score + " | " + team2Score + " Gewinn: " + unit.getWin());
								}
							}
							if ((bet == 3 && fetch) || (bet == 1 && !fetch)) {
								int tip = 3;
								if (tip == winning) {
									//AwayTeam won
									transferService.deposit(unit.getConsumer(), unit.getWin());
									unit.setTitle(soccerBet.getHomeTeam() + " Vs. " + soccerBet.getAwayTeam() + " Wetteinsatz: " + unit.getMoneyBet()
										+ " You Won with " + soccerBet.getAwayTeam() + " " + team1Score + " | " + team2Score + " Gewinn: " + unit.getWin());
									System.out.println(unit.getTitle());
								}
							}
							unit.getOriginal().setActive(false);
							uSoccerBetRepository.save(unit);
						}
					}
				}
			}

		}
	}

}
