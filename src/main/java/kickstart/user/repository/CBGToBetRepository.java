// package kickstart.user.repository;

// import java.util.Optional;

// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;

// import kickstart.bet.USoccerBet;
// import kickstart.user.data.CBGToBet;
// import kickstart.user.data.CustomerToBettingGroup;

// @Repository
// public interface CBGToBetRepository extends JpaRepository<CBGToBet, Long> {
//     Optional<CBGToBet> findByCBGAndBet(CustomerToBettingGroup cbg, USoccerBet bet);
// }