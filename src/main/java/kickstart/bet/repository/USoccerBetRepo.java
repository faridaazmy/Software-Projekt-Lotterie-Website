package kickstart.bet.repository;

import kickstart.bet.USoccerBet;
import kickstart.user.data.Consumer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface USoccerBetRepo extends JpaRepository<USoccerBet, Integer> {
	List<USoccerBet> findByConsumer(Consumer consumer);
}
