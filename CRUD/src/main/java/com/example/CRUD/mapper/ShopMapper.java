package com.example.CRUD.mapper;

import org.springframework.stereotype.Component;

import com.example.CRUD.dto.ShopDto;
import com.example.CRUD.entity.MstShop;

@Component
public class ShopMapper {
    public ShopDto toDto(MstShop entity){
        ShopDto dto = new ShopDto();
        if(entity==null){
            return null;
        }
        dto.setShopId(entity.getShopId());
        dto.setShopName(entity.getShopName());
        dto.setCategory(entity.getCategory());
        dto.setEstablishedSince(entity.getEstablishedSince());
        dto.setFounder(entity.getFounder());
        return dto;
    }

    public MstShop toEntity(ShopDto dto){
        MstShop entity = new MstShop();
        if(dto==null){
            return null;
        }
        entity.setShopName(dto.getShopName());
        entity.setCategory(dto.getCategory());
        entity.setEstablishedSince(dto.getEstablishedSince());
        entity.setFounder(dto.getFounder());
        return entity;
    }

    public MstShop updateEntity(ShopDto dto, MstShop entity){
        if(dto==null || entity==null){
            return null;
        }
        if(dto.getShopName()!=null){
            entity.setShopName(dto.getShopName());
        }
        if(dto.getCategory()!=null){
            entity.setCategory(dto.getCategory());
        }
        if(dto.getEstablishedSince()!=null){
            entity.setEstablishedSince(dto.getEstablishedSince());
        }
        if(dto.getFounder()!=null){
            entity.setFounder(dto.getFounder());
        }
        return entity;
    }
}
