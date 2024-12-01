package kickstart.bet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.javamoney.moneta.Money;
import org.json.JSONArray;
import org.json.JSONObject;
import org.salespointframework.catalog.Product;
import org.springframework.stereotype.Service;

import java.io.*;
import java.net.URL;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
	 * @throws IOException Falls ein Problem beim Lesen der Dateien auftritt.
	 */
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
	/**
	 * Erstellt Fußballwetten basierend auf den übergebenen JSON-Daten.
	 *
	 * @param data Die JSON-Daten, die die Wetten beschreiben.
	 */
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
	/**
	 * Liest den Inhalt einer Datei und gibt ihn als String zurück.
	 *
	 * @param filePath Der Pfad zur Datei.
	 * @return Der Inhalt der Datei als String.
	 * @throws IOException Falls ein Problem beim Lesen der Datei auftritt.
	 */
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
	/**
	 * Erstellt Lottowetten, falls noch keine existieren.
	 */
	public void createLottos(){
		List<Bet> lottos = betRepository.findAll().toList();
		if (lottos.isEmpty()) {
			betRepository.save(new Lotto(Money.of(10,"EUR"),Money.of(10000,"EUR"),"lotto1", LocalDateTime.now().plusDays(7)));
		}
	}
	/**
	 * Fügt eine Benutzerspezifische Fußballwette hinzu.
	 *
	 * @param amount Der Wetteinsatz.
	 * @param id Die Produkt-ID der Wette.
	 * @param button Der Knopf, der die Wette beschreibt.
	 */
	public void addUSoccerBet(Money amount, Product.ProductIdentifier id, int button ){
		USoccerBet uSoccerBet = new USoccerBet(amount, betRepository.findBetById(id), button);
		System.out.println("Added USoccerBet" + uSoccerBet.getID());
	}



}
