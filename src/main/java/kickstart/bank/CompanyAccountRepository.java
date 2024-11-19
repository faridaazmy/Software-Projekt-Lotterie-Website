package kickstart.bank;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Annotation
@Repository
// Interface extending CrudRepository
public interface CompanyAccountRepository extends JpaRepository<Transfer, Integer> {

}