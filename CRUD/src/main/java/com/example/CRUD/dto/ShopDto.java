package com.example.CRUD.dto;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(
    name = "Shop",
    description = "Schema to hold shop information"
)
public class ShopDto {

    @Schema(
        description = "Shop id", example = "1"
    )
    @Pattern(regexp = "(^$|[0-9])", message = "Shop will be never null")
    private Integer shopId;

    @Schema(
        description = "Name of shop",
        example = "ABCDE"
    )
    @NotEmpty(message = "Shop name is not null")
    private String shopName;

    @Schema(
        description = "Category of shop",
        example = "Sport"
    )
    @NotEmpty(message = "Category is not null")
    private String category;

    @Schema(
        description = "Date for shop when the shop established",
        example = "1991-06-20"
    )
    @NotEmpty(
        message = "Establish date can't be null"
    )
    private LocalDate establishedSince;

    @Schema(
        description = "Founder's name",
        example = "Alexander"
    )
    @NotNull(
        message = "Founder's nama can't be null"
    )
    private String founder;
}
