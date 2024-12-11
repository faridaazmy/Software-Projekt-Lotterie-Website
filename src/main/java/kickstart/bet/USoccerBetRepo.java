package kickstart.bet;

import org.jmolecules.ddd.annotation.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface USoccerBetRepo extends JpaRepository<USoccerBet, Integer> {
}
