package kickstart.welcome.BetTest;

import kickstart.bet.ULotto;
import kickstart.bet.repository.ULottoRepo;
import kickstart.bet.ULottoService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;

public class ULottoServiceTest {

	@InjectMocks
	private ULottoService uLottoService;

	@Mock
	private ULottoRepo uLottoRepo;

	public ULottoServiceTest() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testSave() {
		ULotto uLotto = new ULotto();
		uLottoService.save(uLotto);
		verify(uLottoRepo, times(1)).save(uLotto);
	}
}
