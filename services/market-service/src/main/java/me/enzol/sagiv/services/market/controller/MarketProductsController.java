package me.enzol.sagiv.services.market.controller;

import me.enzol.sagiv.services.market.MarketApplication;
import me.enzol.sagiv.services.market.inventory.MarketInventoryService;
import me.enzol.sagiv.services.market.model.product.MarketProduct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/" + MarketApplication.API_VERSION + "/products")
public class MarketProductsController {

    @Autowired
    private MarketInventoryService inventoryService;

    @GetMapping("products")
    public List<MarketProduct> getProducts() {
        return inventoryService.findAll();
    }

    @GetMapping("")


}
