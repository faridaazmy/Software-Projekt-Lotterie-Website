package kickstart.bank;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// Annotation
@Repository
// Interface extending CrudRepository
public interface VoucherRepository extends JpaRepository<Voucher, Integer> {

	public Optional<Voucher> findByName(final String name);

}
