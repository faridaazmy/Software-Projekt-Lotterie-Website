package kickstart.bank.repository;

import kickstart.bank.data.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


// Annotation
@Repository
// Interface extending CrudRepository
public interface CouponRepository extends JpaRepository<Coupon, Integer> {

	List<Coupon> findByCode(String code);
}
