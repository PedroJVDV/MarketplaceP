package com.pedrojvdv.marketplace.database.repository.discount;

import com.pedrojvdv.marketplace.database.model.discount.DiscountEntity;
import com.pedrojvdv.marketplace.database.model.product.ProductEntity;
import com.pedrojvdv.marketplace.enums.discount.DiscountActive;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface IDiscountRepository extends JpaRepository<DiscountEntity, Long> {

    @NullMarked
    Optional<DiscountEntity> findById(Long id);

    //TODO: NEW STRUCTURE ABOUT QUERY PARAMS... AT THIS TIME THAT ARE NOT GOOD!

    @Query("""
            SELECT d.discountValue AS discountValue, d.discountActive AS discountActive
            FROM DiscountEntity d
            WHERE d.discountValue = :discountValue
            """)
    List<DiscountSelectionProjection> getByDiscountValue(BigDecimal discountValue);

    @Query("""
            SELECT d.discountValue AS discountValue, d.discountActive AS discountActive
            FROM DiscountEntity d
            """)
    List<DiscountSelectionProjection> findAllDiscounts();

    @Query("""
            SELECT d.discountValue AS discountValue, d.discountActive AS discountActive
            FROM DiscountEntity d
            WHERE d.discountActive = DiscountActive.YES
            """)
    List<DiscountSelectionProjection> getByActiveDiscount(DiscountActive discountActive);

    @Query("""
            SELECT d.discountValue AS discountValue, d.discountActive AS discountActive
            FROM DiscountEntity d
            WHERE d.discountActive = DiscountActive.NO
            """)
    List<DiscountSelectionProjection> getByInactiveDiscount(DiscountActive discountActive);

    Long product(Set<ProductEntity> product);
}
