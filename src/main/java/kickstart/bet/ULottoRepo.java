package kickstart.bet;

import kickstart.user.data.Consumer;
import org.jmolecules.ddd.annotation.Repository;
import org.salespointframework.catalog.Catalog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;

@Repository
public interface ULottoRepo extends JpaRepository<ULotto, Integer> {
    Collection<? extends UBet> findByConsumer(Consumer consumer);
}
