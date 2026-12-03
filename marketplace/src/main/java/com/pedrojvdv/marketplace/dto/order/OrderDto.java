package com.pedrojvdv.marketplace.dto.order;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderDto {

    @NotNull
    @NotBlank
    private Long orderId;
    private Integer quantity;
    @NotNull
    @NotBlank
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    private LocalDateTime orderTime;

    @NotNull
    @NotBlank
    private String usernameLogin;
    @NotNull
    @NotBlank
    private Long userId;
    @NotNull
    @NotBlank
    private Long productId;
    private Long discountId;
}
