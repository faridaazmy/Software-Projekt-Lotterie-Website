package kickstart.bet;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.Duration;
import java.time.LocalDateTime;

@Configuration
public class ClockConfig {

	private Clock clock = Clock.systemDefaultZone();

	@Bean
	public Clock clock() {
		return clock;
	}

	public void advanceOneDay() {
		clock = Clock.offset(clock, Duration.ofDays(1));
		System.out.println("Neue Zeit im ClockConfig: " + LocalDateTime.now(clock));
	}
}
