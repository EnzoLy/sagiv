package me.enzol.sagiv.api.model;

import java.math.BigDecimal;

public interface IProduct {

    String getId();

    String getName();

    String getDescription();

    String getCategory();

    BigDecimal getBuyPrice();
    BigDecimal getSellPrice();
}
