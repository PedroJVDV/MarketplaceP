package com.pedrojvdv.marketplace.database.model.wish;


import com.pedrojvdv.marketplace.database.model.product.ProductEntity;
import com.pedrojvdv.marketplace.database.model.user.UserEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "wish_list")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class WishListEntity {

    @Id
    @GeneratedValue
    private Long id;

    @Column(name = "wishList_group_name",  nullable = false, unique = true)
    private String wishListGroupName;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity users;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private ProductEntity product;
}
