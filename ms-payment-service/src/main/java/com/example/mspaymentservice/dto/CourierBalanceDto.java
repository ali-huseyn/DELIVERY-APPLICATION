package com.example.mspaymentservice.dto;
import lombok.*;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class CourierBalanceDto {

    private Long courierId;
    private BigDecimal balance;
    private BigDecimal totalBalance;
}

