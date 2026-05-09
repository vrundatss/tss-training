package com.tss.orderapp.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.*;

@Data
public class OrderRequestDto {
    @NotNull
    private Long customerId;

    @NotEmpty
    private List<Long> productIds;
}
