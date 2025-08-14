package me.enzol.sagiv.services.market.repository;

@Repository
public interface InventoryItemRepository extends MongoRepository<InventoryItem, String> {
    List<InventoryItem> findByProductId(String productId);
    List<InventoryItem> findByLocationCode(String locationCode);
    List<InventoryItem> findByExpirationDateBefore(LocalDate date);
    List<InventoryItem> findByExpirationDateAfter(LocalDate date);
    List<InventoryItem> findByProductIdAndExpirationDateAndLocationCode(
        String productId, LocalDate expirationDate, String locationCode);
    
    @Query("{'itemCounts.FRESH': {$gt: 0}}")
    List<InventoryItem> findWithFreshItems();
    
    @Query("{'expirationDate': {$gt: ?0, $lt: ?1}}")
    List<InventoryItem> findExpiringBetween(LocalDate startDate, LocalDate endDate);
}