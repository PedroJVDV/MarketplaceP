package com.pedrojvdv.marketplace.database.model.discount;

import com.pedrojvdv.marketplace.database.model.order.OrderEntity;
import com.pedrojvdv.marketplace.database.model.product.ProductEntity;
import com.pedrojvdv.marketplace.database.model.sale.SaleEntity;
import com.pedrojvdv.marketplace.enums.discount.DiscountActive;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "discount")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class DiscountEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "discount_value", nullable = false)
    private BigDecimal discountValue;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DiscountActive discountActive;

    @OneToMany(mappedBy = "discount", fetch = FetchType.LAZY)
    private Set<OrderEntity> order = new HashSet<>();

    @OneToMany(mappedBy = "discount", fetch = FetchType.LAZY)
    private Set<ProductEntity> product = new HashSet<>();

    @OneToMany(mappedBy = "discount", fetch = FetchType.LAZY)
    private Set<SaleEntity> sale = new HashSet<>();

}
