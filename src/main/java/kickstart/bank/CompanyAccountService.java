package kickstart.bank;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
class CompanyAccountService {
	private final CompanyAccountRepository companyAccountRepository;

	public CompanyAccountService(CompanyAccountRepository companyAccountRepository) {
		this.companyAccountRepository = companyAccountRepository;
	}

	public Transfer save(Transfer transfer) {
		return companyAccountRepository.save(transfer);
	}

	public List<Transfer> findAll() {
		return companyAccountRepository.findAll();
	}

	public Transfer findById(int id) {
		return companyAccountRepository.findById(id)
			.orElseThrow(() -> new RuntimeException("Transfer not found"));
	}

}