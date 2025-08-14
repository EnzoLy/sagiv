package me.enzol.sagiv.core.inventory.model.product;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import me.enzol.sagiv.api.model.IProduct;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Getter
@Setter
@NoArgsConstructor
public abstract class Product implements IProduct {

    private String id;
    private String name;
    private BigDecimal price;
    private String description;
    private String category;

    private BigDecimal buyPrice;
    private BigDecimal sellPrice;

    private Map<String, ProductAspect> aspects = new HashMap<>();

    public Product(String id) {
        this.id = id;
    }

    public void addAspect(ProductAspect aspect) {
        if (aspect != null && aspect.getType() != null) {
            aspects.put(aspect.getClass().getSimpleName(), aspect);
        }
    }

    public Optional<ProductAspect> getAspect(String type) {
        return aspects.values().stream().filter(
                aspect -> aspect.getType().equalsIgnoreCase(type)
        ).findFirst();
    }

    public <T extends ProductAspect> T getAspect(Class<T> type) {
        return (T) aspects.get(type.getSimpleName());
    }

    public void removeAspect(ProductAspect aspect) {
        if (aspect != null && aspect.getType() != null) {
            aspects.remove(aspect.getClass().getSimpleName());
        }
    }

    public boolean hasAspect(String aspectType) {
        return aspects.values().stream().anyMatch(
                aspect -> aspect.getType().equalsIgnoreCase(aspectType)
        );
    }

    public boolean hasAspect(Class<? extends ProductAspect> aspectType) {
        return aspects.containsKey(aspectType.getSimpleName());
    }

    public void removeAspect(String aspectType) {
        aspects.values().removeIf(
                aspect -> aspect.getType().equalsIgnoreCase(aspectType)
        );
    }
}
