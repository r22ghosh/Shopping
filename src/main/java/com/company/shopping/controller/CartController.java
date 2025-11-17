package com.company.shopping.controller;

import com.company.shopping.dto.CartDTO;
import com.company.shopping.exception.ClientNotFoundException;
import com.company.shopping.exception.InvalidCartException;
import com.company.shopping.service.PricingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final PricingService pricingService;

    public CartController(PricingService pricingService) { this.pricingService = pricingService; }

    @PostMapping("/total")
    public ResponseEntity<CartDTO> total(@Valid @RequestBody CartDTO req) {
        return ResponseEntity.ok(pricingService.calculateTotal(req));
    }

    @ExceptionHandler(ClientNotFoundException.class)
    public ResponseEntity<Map<String,String>> handleClientNotFound(ClientNotFoundException ex) {
        Map<String,String> body = new HashMap();
        body.put("error", "client_not_found");
        body.put("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler({InvalidCartException.class, MethodArgumentNotValidException.class})
    public ResponseEntity<Map<String,String>> handleBadRequest(Exception ex) {
        Map<String,String> body = new HashMap();
        body.put("error", "bad_request");
        body.put("message", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
}
