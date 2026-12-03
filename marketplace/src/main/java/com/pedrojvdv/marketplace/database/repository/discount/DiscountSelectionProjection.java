package com.pedrojvdv.marketplace.database.repository.discount;

import com.pedrojvdv.marketplace.enums.discount.DiscountActive;

import java.math.BigDecimal;

public interface DiscountSelectionProjection {

    BigDecimal getDiscountValue();
    DiscountActive getDiscountActive();
}
