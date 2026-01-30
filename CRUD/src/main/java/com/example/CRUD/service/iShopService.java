package com.example.CRUD.service;

import java.time.LocalDate;
import java.util.List;

import com.example.CRUD.dto.ShopDto;

public interface iShopService {
    ShopDto createNewShop(String shopName,String category,LocalDate establishedSince,String founder);
    List<ShopDto> fetchShop(String shopName, String category);
    ShopDto updateShop(ShopDto dto);
    boolean deleteShop(Integer id);
}
