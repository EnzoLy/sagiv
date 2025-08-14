package me.enzol.sagiv.services.market.model.product;

import lombok.Getter;
import lombok.Setter;
import me.enzol.sagiv.core.inventory.model.product.Product;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter @Setter
@Document(collection = "market_products")
public class MarketProduct extends Product {

    public MarketProduct(String id) {
        super(id);
    }
}