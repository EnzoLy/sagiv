package me.enzol.sagiv.services.market.model.product.aspect;

import lombok.Getter;
import lombok.Setter;
import me.enzol.sagiv.core.inventory.model.product.ProductAspect;

@Getter
@Setter
public class ClothingAspect implements ProductAspect {
    private String size;
    private String color;
    private String material;
    private String brand;
    private String careInstructions;
    private String gender;
    
    @Override
    public String getType() {
        return "CLOTHING";
    }
}