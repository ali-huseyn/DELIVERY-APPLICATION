package com.example.mspaymentservice.controller;

import com.example.mspaymentservice.dto.CourierBalanceDto;
import com.example.mspaymentservice.entity.CourierBalanceEntity;
import com.example.mspaymentservice.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/payments")
public class PaymentController {
    private final PaymentService paymentService;


//    Method	Endpoint	Funksiya
//    GET	/payments/couriers/{courierId}/balance	Cari balans
//    GET	/payments/couriers/{courierId}/turnover	Ümumi qazanc
//    GET	/payments/couriers/{courierId}/history	Payment tarixçəsi
    @GetMapping("/couriers/{courierId}/balance")
    public CourierBalanceEntity getCourierBalanceDto(@PathVariable Long courierId) {

        return paymentService.getCourierBalance(courierId);

    }

}
