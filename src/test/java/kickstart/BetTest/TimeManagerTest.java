package kickstart.BetTest;

import kickstart.bet.TimeManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.*;

class TimeManagerTest {

    private TimeManager timeManager;
    private Clock fixedClock;

    @BeforeEach
    void setUp() throws NoSuchFieldException, IllegalAccessException {
        
        fixedClock = Clock.fixed(Instant.parse("2025-01-01T00:00:00Z"), ZoneId.systemDefault());
        
        
        timeManager = TimeManager.getInstance();
        
        
        Field clockField = TimeManager.class.getDeclaredField("clock");
        clockField.setAccessible(true); 
        clockField.set(timeManager, fixedClock); 
    }

    @Test
    void testGetCurrentTime() throws NoSuchFieldException, IllegalAccessException {
        
        Clock fixedClock = Clock.fixed(Instant.parse("2025-01-01T00:00:00Z"), ZoneId.of("UTC"));
    
        
        timeManager = TimeManager.getInstance();
        Field clockField = TimeManager.class.getDeclaredField("clock");
        clockField.setAccessible(true); 
        clockField.set(timeManager, fixedClock);
    
        
        LocalDateTime currentTime = timeManager.getCurrentTime();
        
        
        assertEquals(LocalDateTime.of(2025, 1, 1, 0, 0, 0, 0), currentTime, "2025-01-01T00:00 в UTC");
    }
    

    @Test
    void testAdvanceOneDay() throws NoSuchFieldException, IllegalAccessException {
        
        Clock fixedClock = Clock.fixed(Instant.parse("2025-01-01T00:00:00Z"), ZoneId.of("UTC"));
    
        
        timeManager = TimeManager.getInstance();
        Field clockField = TimeManager.class.getDeclaredField("clock");
        clockField.setAccessible(true); 
        clockField.set(timeManager, fixedClock);
    
        
        timeManager.advanceOneDay();
    
        
        Clock currentClock = (Clock) clockField.get(timeManager);
        LocalDateTime currentTimeAfterAdvance = LocalDateTime.now(currentClock);
    
        
        assertEquals(LocalDateTime.of(2025, 1, 2, 0, 0, 0, 0), currentTimeAfterAdvance, "2025-01-02T00:00 в UTC");
    }
    
}
