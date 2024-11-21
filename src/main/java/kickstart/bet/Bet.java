package kickstart.bet;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;
import org.javamoney.moneta.Money;
import org.salespointframework.catalog.Product;

@NoArgsConstructor
@Getter
@Setter
@Entity
public abstract class Bet extends Product {
	private LocalDateTime endDate = null;
	private boolean active = false;


	public Bet(String name, Money price, LocalDateTime endDate){
		super(name, price);
		this.endDate = endDate;
		active = true;
	}

	public LocalDateTime getEndDate(){
		return endDate;
	}
	public Boolean isActive(){return active;}
	public void setActive(boolean active){this.active = active;}
}

