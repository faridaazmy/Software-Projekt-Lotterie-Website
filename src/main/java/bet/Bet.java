package bet;

import java.time.LocalDateTime;

public abstract class Bet {
	private String name = null;
	private LocalDateTime startDate = null;
	private LocalDateTime endDate = null;


	public Bet(String name, LocalDateTime startDate, LocalDateTime endDate){
		this.name = name;
		this.startDate = startDate;
		this.endDate = endDate;
	}

	public String getName(){
		return name;
	}

	public LocalDateTime getStartDate(){
		return startDate;
	}
	public LocalDateTime getEndDate(){
		return endDate;
	}
}

