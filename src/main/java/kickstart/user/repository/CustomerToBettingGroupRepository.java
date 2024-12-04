package kickstart.user.repository;

import kickstart.user.data.CustomerBettingGroupID;
import kickstart.user.data.CustomerToBettingGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

@Repository
/**
 * Repository um CustomerToBettingGroup Beziehungen zu speichern.
 */
public interface CustomerToBettingGroupRepository extends JpaRepository<CustomerToBettingGroup, CustomerBettingGroupID> {

}
