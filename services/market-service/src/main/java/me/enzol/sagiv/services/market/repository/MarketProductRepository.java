package me.enzol.sagiv.services.market.repository;

import me.enzol.sagiv.services.market.model.product.MarketProduct;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface MarketProductRepository extends MongoRepository<MarketProduct, String> {

    List<MarketProduct> findByFeatured(boolean featured);
    List<MarketProduct> findByVendor(String vendor);
    List<MarketProduct> findByTagsContaining(String tag);
    List<MarketProduct> findByMarketPriceLessThan(BigDecimal price);
    List<MarketProduct> findByStockQuantityGreaterThan(int quantity);

    @Query("{'aspects.PERISHABLE': {$exists: true}}")
    List<MarketProduct> findPerishableProducts();

    @Query("{'aspects.ELECTRONIC': {$exists: true}}")
    List<MarketProduct> findElectronicProducts();

    @Query("{'aspects.ELECTRONIC.brand': ?0}")
    List<MarketProduct> findElectronicsByBrand(String brand);

    @Query("{'aspects.PERISHABLE': {$exists: true}, 'aspects.PERISHABLE.expirationDate': {$gt: ?0}}")
    List<MarketProduct> findNonExpiredProducts(LocalDate date);

    @Query("{'aspects.CLOTHING': {$exists: true}}")
    List<MarketProduct> findClothingProducts();

    @Query("{'aspects.BOOK': {$exists: true}}")
    List<MarketProduct> findBookProducts();

}
