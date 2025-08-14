package me.enzol.sagiv.services.market.factory;

import me.enzol.sagiv.core.inventory.model.product.ProductAspect;
import me.enzol.sagiv.services.market.model.product.aspect.BookAspect;
import me.enzol.sagiv.services.market.model.product.aspect.ClothingAspect;
import me.enzol.sagiv.services.market.model.product.aspect.ElectronicAspect;
import me.enzol.sagiv.services.market.model.product.aspect.PerishableAspect;
import org.springframework.stereotype.Component;

@Component
public class AspectFactory {

    public enum AspectType {
        PERISHABLE,
        ELECTRONIC,
        CLOTHING,
        BOOK
    }
    
    public ProductAspect createAspect(AspectType aspectType) {
        return switch (aspectType) {
            case PERISHABLE -> new PerishableAspect();
            case ELECTRONIC -> new ElectronicAspect();
            case CLOTHING -> new ClothingAspect();
            case BOOK -> new BookAspect();
        };
    }
}