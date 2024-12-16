package kickstart.bet;

import java.time.Clock;
import java.time.Duration;
import java.time.LocalDateTime;

public class TimeManager {

	private static TimeManager instance;
	private Clock clock;

	private TimeManager() {
		this.clock = Clock.systemDefaultZone();
	}

	public static synchronized TimeManager getInstance() {
		if (instance == null) {
			instance = new TimeManager();
		}
		return instance;
	}

	public LocalDateTime getCurrentTime() {
		return LocalDateTime.now(clock);
	}

	public void advanceOneDay() {
		clock = Clock.offset(clock, Duration.ofDays(1));
		System.out.println("Neue Zeit in TimeManager: " + LocalDateTime.now(clock));
	}
}
