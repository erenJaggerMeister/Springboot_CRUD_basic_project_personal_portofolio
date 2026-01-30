package com.example.CRUD.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data @AllArgsConstructor
public class ResponseDto<T> {
    @Schema(
        description = "Status code in the response"
    )
    private String statusCode;

    @Schema(
        description = "Status message in the response"
    )
    private String statusMsg;

    @Schema(
        description = "Result data"
    )
    private T dataResponse;
}
