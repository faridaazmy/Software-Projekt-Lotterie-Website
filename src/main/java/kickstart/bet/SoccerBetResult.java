package kickstart.bet;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor

public class SoccerBetResult {


	@Id
	@GeneratedValue
	private Long ID;

	private String jsonId;
	private String Team1;
	private String Team2;
	private int Team1Score;
	private int Team2Score;

	public SoccerBetResult(String jsonId, String team1, String team2, int team1Score, int team2Score) {
		this.jsonId = jsonId;
		this.Team1 = team1;
		this.Team2 = team2;
		this.Team1Score = team1Score;
		this.Team2Score = team2Score;
	}

}
