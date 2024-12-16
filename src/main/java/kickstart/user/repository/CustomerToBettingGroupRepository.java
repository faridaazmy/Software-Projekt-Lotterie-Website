package kickstart.user.repository;

import kickstart.user.data.BettingGroup;
import kickstart.user.data.Customer;
import kickstart.user.data.CustomerBettingGroupID;
import kickstart.user.data.CustomerToBettingGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
/**
 * Repository um CustomerToBettingGroup Beziehungen zu speichern.
 */
public interface CustomerToBettingGroupRepository extends JpaRepository<CustomerToBettingGroup, CustomerBettingGroupID> {
    CustomerToBettingGroup findByBettingGroupAndCustomer(BettingGroup bettingGroup, Customer customer);
}
