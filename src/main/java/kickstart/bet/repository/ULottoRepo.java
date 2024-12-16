package kickstart.bet.repository;

import kickstart.bet.UBet;
import kickstart.bet.ULotto;
import kickstart.user.data.Consumer;
import org.jmolecules.ddd.annotation.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;

@Repository
public interface ULottoRepo extends JpaRepository<ULotto, Integer> {
    Collection<? extends UBet> findByConsumer(Consumer consumer);
}
