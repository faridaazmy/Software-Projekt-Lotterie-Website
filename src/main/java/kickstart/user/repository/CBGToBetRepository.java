package kickstart.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import kickstart.user.data.CBGToBet;
import kickstart.user.data.CustomerToBettingGroup;
import kickstart.bet.UBet;

@Repository
public interface CBGToBetRepository extends JpaRepository<CBGToBet, Long> {
    //Optional<CBGToBet> findByCustomerToBettingGroupAndUBet(CustomerToBettingGroup cbg, UBet bet);
}