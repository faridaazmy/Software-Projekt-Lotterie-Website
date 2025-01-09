package kickstart.bank;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// Annotation
@Repository
// Interface extending CrudRepository
public interface CouponRepository extends JpaRepository<Coupon, Integer> {

	public Optional<Coupon> findByCode(String code);
}
