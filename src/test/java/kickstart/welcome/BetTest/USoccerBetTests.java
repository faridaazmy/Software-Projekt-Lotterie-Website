package kickstart.welcome.BetTest;

import kickstart.bet.SoccerBet;
import kickstart.bet.USoccerBet;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.javamoney.moneta.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class USoccerBetTests {

	private SessionFactory sessionFactory;

	@BeforeEach
	protected void setUp() throws Exception {

		final StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure().build();

		try {
			sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
		}
		catch (Exception e) {
			StandardServiceRegistryBuilder.destroy(registry);
		}
	}




	@Test
	public void createUSoccerBet(){
		SoccerBet soccerBet = new SoccerBet("9ed1a012d0748a8abf285528d47882f4", "Bayern Munich", "Augsburg", 1.0, 2.0, 4.0, "2024-11-22T19:30:00Z", "soccer_germany_bundesliga");
		USoccerBet createdBet = new USoccerBet(Money.of(0.0, "EUR"), soccerBet, 35);
		try (Session session = sessionFactory.openSession()) {
			session.beginTransaction();
			session.persist(createdBet);
			session.getTransaction().commit();
		}
	}
}

