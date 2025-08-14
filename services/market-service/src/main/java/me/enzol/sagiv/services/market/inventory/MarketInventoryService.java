package me.enzol.sagiv.services.market.inventory;

import me.enzol.sagiv.api.service.IInventoryService;
import me.enzol.sagiv.core.inventory.model.product.ProductAspect;
import me.enzol.sagiv.services.market.factory.AspectFactory;
import me.enzol.sagiv.services.market.model.product.MarketProduct;
import me.enzol.sagiv.services.market.model.product.aspect.PerishableAspect;
import me.enzol.sagiv.services.market.repository.MarketProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MarketInventoryService implements IInventoryService<MarketProduct> {

    private final MarketProductRepository marketProductRepository;
    private final AspectFactory aspectFactory;

    public MarketInventoryService(
            MarketProductRepository marketProductRepository,
            AspectFactory aspectFactory) {
        this.marketProductRepository = marketProductRepository;
        this.aspectFactory = aspectFactory;
    }

    @Override
    public List<MarketProduct> findAll() {
        return new ArrayList<>(marketProductRepository.findAll());
    }

    @Override
    public Optional<MarketProduct> findById(String id) {
        return marketProductRepository.findById(id);
    }

    @Override
    public MarketProduct save(MarketProduct product) {
        return marketProductRepository.save(product);
    }

    @Override
    public MarketProduct getById(String id) {
        return marketProductRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(String id) {
        marketProductRepository.deleteById(id);
    }

    @Override
    public void delete(MarketProduct product) {
        marketProductRepository.delete(product);
    }

    @Override
    public void deleteAll() {
        marketProductRepository.deleteAll();
    }

    @Override
    public void saveAll() {
        // Implementation may need to be adjusted
        marketProductRepository.saveAll(marketProductRepository.findAll());
    }

    // Market-specific methods
    public List<MarketProduct> findFeaturedProducts() {
        return marketProductRepository.findByFeatured(true);
    }

    public List<MarketProduct> findByVendor(String vendor) {
        return marketProductRepository.findByVendor(vendor);
    }

    public List<MarketProduct> findByTag(String tag) {
        return marketProductRepository.findByTagsContaining(tag);
    }

    // Aspect-based methods
    public List<MarketProduct> findProductsByAspect(String aspectType) {
        return marketProductRepository.findAll().stream()
                .filter(product -> product.hasAspect(aspectType))
                .collect(Collectors.toList());
    }

    public List<MarketProduct> findProductsByAspects(List<String> aspectTypes) {
        return marketProductRepository.findAll().stream()
                .filter(product -> aspectTypes.stream().anyMatch(product::hasAspect))
                .collect(Collectors.toList());
    }

    public List<MarketProduct> findPerishableProducts() {
        return marketProductRepository.findPerishableProducts();
    }

    public List<MarketProduct> findNonExpiredProducts() {
        return marketProductRepository.findNonExpiredProducts(LocalDate.now());
    }

    public List<MarketProduct> findElectronicProducts() {
        return marketProductRepository.findElectronicProducts();
    }

    public List<MarketProduct> findElectronicsByBrand(String brand) {
        return marketProductRepository.findElectronicsByBrand(brand);
    }

    public List<MarketProduct> findClothingProducts() {
        return marketProductRepository.findClothingProducts();
    }

    public List<MarketProduct> findBookProducts() {
        return marketProductRepository.findBookProducts();
    }

    public List<MarketProduct> findFreshProducts() {
        return marketProductRepository.findAll().stream()
                .filter(product ->
                        product.hasAspect(PerishableAspect.class) &&
                        !product.getAspect(PerishableAspect.class).isExpired())
                .toList();
    }

    public List<MarketProduct> findExpiredProducts() {
        return marketProductRepository.findAll().stream()
                .filter(product ->
                        product.hasAspect(PerishableAspect.class) &&
                        product.getAspect(PerishableAspect.class).isExpired())
                .toList();
    }

    public MarketProduct addAspectToProduct(String productId, AspectFactory.AspectType aspectType) {
        MarketProduct product = marketProductRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found: " + productId));

        ProductAspect aspect = aspectFactory.createAspect(aspectType);
        product.addAspect(aspect);

        return marketProductRepository.save(product);
    }

    public MarketProduct removeAspectFromProduct(String productId, String aspectType) {
        MarketProduct product = marketProductRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found: " + productId));

        product.removeAspect(aspectType);

        return marketProductRepository.save(product);
    }
}