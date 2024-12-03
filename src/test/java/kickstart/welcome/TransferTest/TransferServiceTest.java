package kickstart.welcome.TransferTest;

import kickstart.bank.CompanyAccountService;
import kickstart.bank.TransferService;
import kickstart.user.repository.CustomerRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;

public class TransferServiceTest {
	private CustomerRepository customerRepository;
	private CompanyAccountService companyAccountService;
	private TransferService transferService;


	@BeforeEach
	protected void setUp() {
		customerRepository = mock(CustomerRepository.class);
		companyAccountService = mock(CompanyAccountService.class);
		transferService = new TransferService(customerRepository, companyAccountService);
	}

	@Test
	public void withdrawalNegativeAmount(){

	}
}


