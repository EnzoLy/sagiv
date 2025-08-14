package me.enzol.sagiv.services.market.model.product.aspect;

import lombok.Getter;
import lombok.Setter;
import me.enzol.sagiv.core.inventory.model.product.ProductAspect;

@Getter
@Setter
public class BookAspect implements ProductAspect {
    private String author;
    private String publisher;
    private String isbn;
    private int pageCount;
    private String language;
    private String genre;
    
    @Override
    public String getType() {
        return "BOOK";
    }
}