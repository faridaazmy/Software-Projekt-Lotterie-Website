package kickstart.user.repository;

import kickstart.user.data.Customer;
import org.salespointframework.useraccount.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

@Repository
/**
 * Repository um Customer zu speichern.
 */
public interface CustomerRepository extends JpaRepository<Customer, Long> {
	Customer findByUserAccount(UserAccount userAccount);
}

