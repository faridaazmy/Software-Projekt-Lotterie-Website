package kickstart.bet;

import org.jmolecules.ddd.annotation.Repository;
import org.salespointframework.catalog.Catalog;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface ULottoRepo extends JpaRepository<ULotto, Integer> {
}
