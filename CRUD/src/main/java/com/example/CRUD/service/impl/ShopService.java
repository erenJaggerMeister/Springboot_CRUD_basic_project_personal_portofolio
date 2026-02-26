package com.example.CRUD.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.CRUD.dto.ShopDto;
import com.example.CRUD.entity.MstShop;
import com.example.CRUD.exception.ShopAlreadyExistsException;
import com.example.CRUD.mapper.ShopMapper;
import com.example.CRUD.repository.ShopRepository;
import com.example.CRUD.service.iShopService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ShopService implements iShopService {
    private ShopRepository shopRepository;
    private ShopMapper shopMapper;

    // @Override
    // public ShopDto createNewShop(String shopName,String category,LocalDate establishedSince,String founder){
    //     try{
    //         ShopDto dto = new ShopDto();
    //         dto.setShopName(shopName);
    //         dto.setCategory(category);
    //         dto.setEstablishedSince(establishedSince);
    //         dto.setFounder(founder);
    //         MstShop entity = shopMapper.toEntity(dto);
    //         entity.setDeleted(false);
    //         MstShop saved = shopRepository.save(entity);
    //         return shopMapper.toDto(saved);
    //     } catch (Exception e){
    //         e.printStackTrace(); 
    //         throw new RuntimeException("Failed to create shop: " + e.getMessage());
    //     }
    // }
    
    @Override
    public ShopDto createNewShop(String shopName, String category, LocalDate establishedSince, String founder) {
        // 1. Check existence
        boolean exists = shopRepository.existsByShopNameAndCategory(shopName, category);
        
        if (exists) {
            // This will now go straight to GlobalExceptionHandler
            throw new ShopAlreadyExistsException("Already found");
        }

        // 2. Logic (No try-catch needed!)
        ShopDto dto = new ShopDto();
        dto.setShopName(shopName);
        dto.setCategory(category);
        dto.setEstablishedSince(establishedSince);
        dto.setFounder(founder);

        MstShop entity = shopMapper.toEntity(dto);
        entity.setDeleted(false);
        MstShop saved = shopRepository.save(entity);
        
        return shopMapper.toDto(saved);
    }

    @Override
    public List<ShopDto> fetchShop(String shopName, String category){
        try{
            List<MstShop> resultData = this.shopRepository.findByShopNameAndCategory(shopName, category);
            return resultData.stream().map(shopMapper::toDto).collect(Collectors.toList());
        } catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("Failed to fetch shop: "+e.getMessage());
        }
    }

    @Override
    public ShopDto updateShop(ShopDto dto){
        try{
            MstShop resultData = this.shopRepository.findById(dto.getShopId()).get();
            MstShop updatedEntity = this.shopMapper.updateEntity(dto, resultData);
            updatedEntity.setUpdatedDate(LocalDateTime.now(ZoneId.of("Asia/Jakarta")));
            MstShop saveEntity = this.shopRepository.save(updatedEntity);
            return this.shopMapper.toDto(saveEntity);
        } catch (Exception e){
            throw new RuntimeException("Failed to update shop: "+e.getMessage());
        }
    }

    @Override
    public boolean deleteShop(Integer id){
        try{
            this.shopRepository.softDeleteByShopId(id);
            return true;
        } catch (Exception e){
            throw new RuntimeException("Failed to delete shop: "+e.getMessage());
        }
    }

}
