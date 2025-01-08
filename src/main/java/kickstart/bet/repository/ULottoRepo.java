package kickstart.bet.repository;

import kickstart.bet.UBet;
import kickstart.bet.ULotto;
import kickstart.user.data.Consumer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface ULottoRepo extends JpaRepository<ULotto, Integer> {
    Collection<? extends UBet> findByConsumer(Consumer consumer);
}
