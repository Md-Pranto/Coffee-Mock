package com.coffee.server.controller;

import com.coffee.server.service.PurchaseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/purchase")
public class PurchaseController {

    private final PurchaseService purchaseService;

    public PurchaseController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @PostMapping
    public ResponseEntity<?> purchaseCoffee(@RequestBody Map<String, Object> request) {
        try {
            String memberId = (String) request.get("memberId");
            String coffeeId = (String) request.get("coffeeId");
            int quantity = (Integer) request.get("quantity"); // Careful with casting from JSON numbers

            Map<String, Object> result = purchaseService.processPurchase(memberId, coffeeId, quantity);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
