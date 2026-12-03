package com.pedrojvdv.marketplace.database.model.product;


import com.pedrojvdv.marketplace.database.model.discount.DiscountEntity;
import com.pedrojvdv.marketplace.database.model.sale.SaleEntity;
import com.pedrojvdv.marketplace.database.model.user.UserEntity;
import com.pedrojvdv.marketplace.database.model.wish.WishListEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "product")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, length = 22, nullable = false, updatable = false)
    private String publicId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer quantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "discount_id") // pode estar redundante, sem problemas!
    private DiscountEntity discount;

    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
    private Set<SaleEntity> sale = new HashSet<>();

    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
    private Set<WishListEntity> wishList = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity users;

}
