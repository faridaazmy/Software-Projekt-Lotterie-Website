package kickstart.bank;


import kickstart.user.data.Consumer;
import org.salespointframework.useraccount.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Annotation
@Repository
// Interface extending CrudRepository
public interface CompanyAccountRepository extends JpaRepository<Transfer, Integer> {

	public List<Transfer> findBySender(Consumer sender);

}