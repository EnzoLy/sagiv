package me.enzol.sagiv.services.market.model.product.aspect;

import lombok.Getter;
import lombok.Setter;
import me.enzol.sagiv.core.inventory.model.product.ProductAspect;

import java.time.LocalDate;

@Getter
@Setter
public class PerishableAspect implements ProductAspect {
    private LocalDate manufacturingDate;
    private LocalDate expirationDate;
    private int shelfLifeDays;
    private boolean refrigerationRequired;
    
    @Override
    public String getType() {
        return "PERISHABLE";
    }
    
    public boolean isExpired() {
        return LocalDate.now().isAfter(expirationDate);
    }
    
    public int getDaysUntilExpiration() {
        if (isExpired()) {
            return 0;
        }
        return (int) LocalDate.now().until(expirationDate).getDays();
    }
}