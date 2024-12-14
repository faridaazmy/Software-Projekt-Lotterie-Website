package kickstart.bet;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;
import org.javamoney.moneta.Money;
import org.salespointframework.catalog.Product;

/**
 * Die Klasse `Bet` repräsentiert eine abstrakte Basis für Wetten, die als Produkte behandelt werden.
 * Jede Wette hat einen Namen, einen Preis, ein Enddatum und einen Status, der angibt, ob die Wette aktiv ist.
 * <p>
 * Die Klasse erweitert die Funktionalität von `Product` und dient als Grundlage für spezifische Wettarten.
 * </p>
 *
 * @author Marlon
 * @version 1.0
 */
@NoArgsConstructor
@Getter
@Setter
@Entity
public abstract class Bet extends Product {
    /**
     * Das Enddatum der Wette, nach dem sie nicht mehr gültig ist.
     */
    private LocalDateTime endDate = null;
    /**
     * Gibt an, ob die Wette aktiv ist.
     */
    private boolean active = false;

    /**
     * Konstruktor für eine neue Wette.
     *
     * @param name    Der Name der Wette.
     * @param price   Der Preis oder Einsatz der Wette.
     * @param endDate Das Enddatum der Wette.
     */
    public Bet(String name, Money price, LocalDateTime endDate){
        super(name, price);
        this.endDate = endDate;
        active = true;
    }

    //public void setActive(boolean active){this.active = active;}
}

