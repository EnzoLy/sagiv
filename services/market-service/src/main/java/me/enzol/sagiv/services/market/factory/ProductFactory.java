package me.enzol.sagiv.services.market.factory;

import me.enzol.sagiv.core.inventory.model.product.Product;
import me.enzol.sagiv.core.inventory.model.product.ProductAspect;
import me.enzol.sagiv.services.market.model.product.MarketProduct;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ProductFactory {

    private final AspectFactory aspectFactory;
    
    public ProductFactory(AspectFactory aspectFactory) {
        this.aspectFactory = aspectFactory;
    }

    public MarketProduct createMarketProduct() {
        return new MarketProduct(UUID.randomUUID().toString());
    }
    
    public MarketProduct convertToMarketProduct(Product product) {
        if (product instanceof MarketProduct) {
            return (MarketProduct) product;
        }
        
        MarketProduct marketProduct = new MarketProduct(product.getId());
        marketProduct.setName(product.getName());
        marketProduct.setDescription(product.getDescription());
        marketProduct.setCategory(product.getCategory());
        marketProduct.setBuyPrice(product.getBuyPrice());
        marketProduct.setSellPrice(product.getSellPrice());
        
        return marketProduct;
    }
    
    public MarketProduct createProductWithAspect(AspectFactory.AspectType aspectType) {
        MarketProduct product = createMarketProduct();
        ProductAspect aspect = aspectFactory.createAspect(aspectType);
        product.addAspect(aspect);
        return product;
    }
}