package bet;

public class ULotto {

	private int[] details = null;
	private Lotto lotto = null;


	public ULotto(Lotto lotto, int[] details) {
		this.lotto = lotto;
		if (details == null) {
			this.details = new int[]{(int) (Math.random() * 50), (int) (Math.random() * 50), (int) (Math.random() * 50), (int) (Math.random() * 50), (int) (Math.random() * 50), (int) (Math.random() * 50), (int) (Math.random() * 10)};
		}
		else {this.details = details;}


	}

	public int[] getDetails(){
		return details;
	}

	public int getWinningAmount{
		if(lotto.getEndDate())
	}
}
