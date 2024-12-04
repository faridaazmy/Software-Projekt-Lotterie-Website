package kickstart.user.repository;
import kickstart.user.data.BettingGroup;
import org.salespointframework.useraccount.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

@Repository
/**
 * Repository um BettingGroups zu speichern und zu finden.
 */
public interface BettingGroupRepository extends JpaRepository<BettingGroup, Long> {
	BettingGroup findByUserAccount(UserAccount userAccount);

}

