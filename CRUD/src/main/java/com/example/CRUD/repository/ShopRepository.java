package com.example.CRUD.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.CRUD.entity.MstShop;

import jakarta.transaction.Transactional;

@Repository
public interface ShopRepository extends JpaRepository<MstShop, Integer> {

    List<MstShop> findByShopNameAndCategory(String shopName, String category);

    @Transactional
    @Modifying
    @Query(value = """
            UPDATE shop_personal_portofolio.shop s SET is_deleted = true WHERE s.shop_id = :id
            """, nativeQuery = true)
    void softDeleteByShopId(@Param("id") Integer id);

    boolean existsByShopNameAndCategory(String shopName, String category);

}
