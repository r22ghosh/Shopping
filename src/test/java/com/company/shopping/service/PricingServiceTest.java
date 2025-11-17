package com.company.shopping.service;

import com.company.shopping.dto.CartDTO;
import com.company.shopping.model.Product;
import com.company.shopping.repo.ClientRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PricingServiceTest {

    @Test
    void individualClientPricing() {
        PricingService svc = new PricingService(new ClientRepository());
        CartDTO dto = new CartDTO();
        dto.setClientId(1L);
        CartDTO.Item it = new CartDTO.Item();
        it.setProduct(Product.HIGH_END_PHONE);
        it.setQuantity(1);
        dto.setItems(List.of(it));

        CartDTO res = svc.calculateTotal(dto);
        assertEquals(0, BigDecimal.valueOf(1500).compareTo(res.getTotal()));
    }

    @Test
    void professionalLowRevPricing() {
        PricingService svc = new PricingService(new ClientRepository());
        CartDTO dto = new CartDTO();
        dto.setClientId(2L);
        CartDTO.Item it = new CartDTO.Item();
        it.setProduct(Product.MID_RANGE_PHONE);
        it.setQuantity(2);
        dto.setItems(List.of(it));

        CartDTO res = svc.calculateTotal(dto);
        assertEquals(0, BigDecimal.valueOf(2 * 600).compareTo(res.getTotal()));
    }

    @Test
    void professionalHighRevPricing() {
        PricingService svc = new PricingService(new ClientRepository());
        CartDTO dto = new CartDTO();
        dto.setClientId(3L);
        CartDTO.Item it = new CartDTO.Item();
        it.setProduct(Product.LAPTOP);
        it.setQuantity(3);
        dto.setItems(List.of(it));

        CartDTO res = svc.calculateTotal(dto);
        assertEquals(0, BigDecimal.valueOf(3 * 900).compareTo(res.getTotal()));
    }

    @Test
    void missingClientShouldThrow() {
        PricingService svc = new PricingService(new ClientRepository());
        CartDTO dto = new CartDTO();
        dto.setClientId(999L);
        CartDTO.Item it = new CartDTO.Item();
        it.setProduct(Product.LAPTOP);
        it.setQuantity(1);
        dto.setItems(List.of(it));

        assertThrows(RuntimeException.class, () -> svc.calculateTotal(dto));
    }
}
