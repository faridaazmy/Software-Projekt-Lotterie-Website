// package kickstart.user.data;

// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.Id;
// import jakarta.persistence.OneToOne;
// import kickstart.bet.Bet;
// import kickstart.bet.USoccerBet;
// import lombok.AllArgsConstructor;
// import lombok.Getter;
// import lombok.NoArgsConstructor;
// import lombok.Setter;

// @Entity
// @NoArgsConstructor
// @Getter @Setter
// public class CBGToBet {
//     @GeneratedValue
//     @Id
//     private Long ID;
//     @OneToOne
//     private CustomerToBettingGroup customerToBettingGroup;
//     @OneToOne
//     private USoccerBet bet;
//     private int leverage = 1;
// }
