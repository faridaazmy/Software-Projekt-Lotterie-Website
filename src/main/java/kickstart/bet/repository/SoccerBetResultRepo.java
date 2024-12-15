package kickstart.bet.repository;

import kickstart.bet.SoccerBetResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SoccerBetResultRepo extends JpaRepository<SoccerBetResult, Integer> {
}
