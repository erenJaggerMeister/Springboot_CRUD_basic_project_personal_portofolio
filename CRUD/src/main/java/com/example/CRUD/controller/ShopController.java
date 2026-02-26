package com.example.CRUD.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.CRUD.constants.ShopConstants;
import com.example.CRUD.dto.ResponseDto;
import com.example.CRUD.dto.ShopDto;
import com.example.CRUD.exception.ShopAlreadyExistsException;
import com.example.CRUD.service.iShopService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;

@Tag(
    name = "CRUD endpoint for shop"
)
@RestController
@RequestMapping(path = "/api", produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
@Validated
public class ShopController {
    private iShopService shopService;

    @Operation(
        summary = "Create new shop"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Success to create new shop"
        ),
        @ApiResponse(
            responseCode = "409",
            description = "Failed to create new shop"
        )
    })
    @PostMapping("/create")
    public ResponseEntity<ResponseDto<ShopDto>> createShop(@RequestParam(required = true) String shopName, @RequestParam(required = true) String category, @RequestParam(required = true) LocalDate establishedSince, @RequestParam(required = true) String founder){
        // try{
        //     ShopDto shopCreated = this.shopService.createNewShop(shopName, category, establishedSince, founder);
        //     return ResponseEntity
        //             .status(HttpStatus.CREATED)
        //             .body(new ResponseDto<ShopDto>(ShopConstants.STATUS_201, ShopConstants.MESSAGE_201, shopCreated));
        // } catch (Exception e){
        //     return ResponseEntity
        //             .status(HttpStatus.CONFLICT)
        //             .body(new ResponseDto<ShopDto>(ShopConstants.STATUS_409, ShopConstants.MESSAGE_409, null));
        // }
        ShopDto shopCreated = this.shopService.createNewShop(shopName, category, establishedSince, founder);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto<ShopDto>(ShopConstants.STATUS_201, ShopConstants.MESSAGE_201, shopCreated));
    }

    @Operation(
        summary = "Get shop",
        description = "Find shop with parameter 'shop name' & 'category'"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Success fetch data"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Not found data"
        )
    })
    @GetMapping("/get")
    public ResponseEntity<ResponseDto<List<ShopDto>>> getShops(@RequestParam String shopName, @RequestParam String category){
        try{
            List<ShopDto> listDataShopFetch = this.shopService.fetchShop(shopName, category);
            if(listDataShopFetch.isEmpty()){
                ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new ResponseDto<List<ShopDto>>(ShopConstants.STATUS_404, ShopConstants.MESSAGE_404+". Not found data shop", null));
            }
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto<List<ShopDto>>(ShopConstants.STATUS_200, ShopConstants.MESSAGE_200, listDataShopFetch));
        } catch (Exception e){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new ResponseDto<List<ShopDto>>(ShopConstants.STATUS_404, ShopConstants.MESSAGE_404+". "+e.getMessage(), null));
        }
    }

    @Operation(
        summary = "Update data shop",
        description = "Update shop with new data"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Success update data shop"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Failed to update data shop"
        )
    })
    @PutMapping("/update")
    public ResponseEntity<ResponseDto<ShopDto>> updateShop(@RequestBody ShopDto dto){
        try{
            ShopDto updateObject = this.shopService.updateShop(dto);
            return ResponseEntity
                    .status(HttpStatus.ACCEPTED)
                    .body(new ResponseDto<ShopDto>(ShopConstants.STATUS_200, ShopConstants.MESSAGE_200, updateObject));
        } catch (Exception e){
            return ResponseEntity
                    .status(HttpStatus.UNPROCESSABLE_CONTENT)
                    .body(new ResponseDto<ShopDto>(ShopConstants.STATUS_404, ShopConstants.MESSAGE_404+" "+e.getMessage(), null));
        }
    }

    @Operation(
        summary = "Delete data shop",
        description = "Do soft delete for datashop"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Success delete shop"
        ),
        @ApiResponse(
            responseCode = "409",
            description = "Failed to delete shop"
        )
    })
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteShop(@RequestParam Integer id){
        try{
            boolean isDeleteObject = this.shopService.deleteShop(id);
            if(isDeleteObject){
                return ResponseEntity.status(HttpStatus.OK).body("Success deleted shop");
            } else {
                return ResponseEntity.status(HttpStatus.CONFLICT).body("Failed to delete shop");
            }
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Failed to do delete process. Message: "+e.getMessage());
        }
    }
}
