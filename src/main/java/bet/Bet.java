package bet;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.javamoney.moneta.Money;
import org.salespointframework.catalog.Product;

public abstract class Bet extends Product {
	private LocalDateTime startDate = null;
	private LocalDateTime endDate = null;


	public Bet(String name, Money price, LocalDateTime startDate, LocalDateTime endDate){
		super(name, price);
		this.startDate = startDate;
		this.endDate = endDate;
	}

	public Bet() {

	}

	public LocalDateTime getStartDate(){
		return startDate;
	}

	public LocalDateTime getEndDate(){
		return endDate;
	}

}

