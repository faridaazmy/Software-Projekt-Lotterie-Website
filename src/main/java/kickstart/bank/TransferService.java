package kickstart.bank;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
class TransferService {
	private final TransferRepository transferRepository;

	public TransferService(TransferRepository transferRepository) {
		this.transferRepository = transferRepository;
	}

	public Transfer save(Transfer transfer) {
		return transferRepository.save(transfer);
	}

	public List<Transfer> findAll() {
		return transferRepository.findAll();
	}

	public Transfer findById(int id) {
		return transferRepository.findById(id)
			.orElseThrow(() -> new RuntimeException("Transfer not found"));
	}

}