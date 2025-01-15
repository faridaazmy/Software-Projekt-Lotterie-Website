package kickstart.bank.repository;


import kickstart.bank.data.Transfer;
import kickstart.user.data.Consumer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Annotation
@Repository
// Interface extending CrudRepository
public interface CompanyAccountRepository extends JpaRepository<Transfer, Integer> {

	public List<Transfer> findBySender(Consumer sender);

}