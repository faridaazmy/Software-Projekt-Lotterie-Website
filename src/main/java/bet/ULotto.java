package bet;

public class ULotto {

	private int[] details = null;


	public ULotto() {
		this.details = new int[]{(int) (Math.random() * 50),(int)(Math.random() * 50),(int)(Math.random() * 50),(int)(Math.random() * 50),(int)(Math.random() * 50),(int)(Math.random() * 50),(int)(Math.random() * 10)};
	}

	public int[] getDetails(){
		return this.details;
	}
}
