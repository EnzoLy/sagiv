package me.enzol.sagiv.services.market.model.product.aspect;

import lombok.Getter;
import lombok.Setter;
import me.enzol.sagiv.core.inventory.model.product.ProductAspect;

@Getter
@Setter
public class ElectronicAspect implements ProductAspect {
    private String brand;
    private String model;
    private String warrantyPeriod;
    private String technicalSpecs;
    private String powerRequirements;
    private boolean wirelessConnectivity;
    
    @Override
    public String getType() {
        return "ELECTRONIC";
    }
}