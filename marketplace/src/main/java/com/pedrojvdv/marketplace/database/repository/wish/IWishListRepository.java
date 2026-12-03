package com.pedrojvdv.marketplace.database.repository.wish;

import com.pedrojvdv.marketplace.database.model.wish.WishListEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IWishListRepository extends JpaRepository<WishListEntity, Long> {

    Optional<WishListEntity> findByWishListGroupName(String wishListGroupName);
    List<WishListEntity> findByUsers_Id(Long userId);
    List<WishListEntity> findByUsers_Email(String email);
    List<WishListEntity> findWishListByUsers_id(Long usersId);
}
