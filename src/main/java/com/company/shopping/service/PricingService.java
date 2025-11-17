package com.company.shopping.service;

import com.company.shopping.dto.CartDTO;
import com.company.shopping.exception.ClientNotFoundException;
import com.company.shopping.exception.InvalidCartException;
import com.company.shopping.model.Product;
import com.company.shopping.model.client.Client;
import com.company.shopping.model.client.IndividualClient;
import com.company.shopping.model.client.ProfessionalClient;
import com.company.shopping.repo.ClientRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PricingService {

    private final ClientRepository clientRepo;
    private static final long REV_THRESHOLD = 10_000_000L;

    public PricingService(ClientRepository clientRepo) { this.clientRepo = clientRepo; }

    public CartDTO calculateTotal(CartDTO req) {
        if (req == null) throw new InvalidCartException("request required");

        Client client = clientRepo.findById(req.getClientId()).orElseThrow(() -> new ClientNotFoundException(req.getClientId()));
        BigDecimal total = BigDecimal.ZERO;

        if (req.getItems() == null || req.getItems().isEmpty()) throw new InvalidCartException("items required");

        for (CartDTO.Item it : req.getItems()) {
            if (it.getQuantity() <= 0) throw new InvalidCartException("quantity must be >= 1");
            BigDecimal unit = unitPrice(client, it.getProduct());
            total = total.add(unit.multiply(BigDecimal.valueOf(it.getQuantity())));
        }

        req.setTotal(total);
        return req;
    }

    private BigDecimal unitPrice(Client client, Product product) {
        if (client instanceof IndividualClient) {
            return switch (product) {
                case HIGH_END_PHONE -> BigDecimal.valueOf(1500);
                case MID_RANGE_PHONE -> BigDecimal.valueOf(800);
                case LAPTOP -> BigDecimal.valueOf(1200);
            };
        }

        // professional
        ProfessionalClient pc = (ProfessionalClient) client;
        boolean highRev = pc.getAnnualRevenue() > REV_THRESHOLD;
        return switch (product) {
            case HIGH_END_PHONE -> BigDecimal.valueOf(highRev ? 1000 : 1150);
            case MID_RANGE_PHONE -> BigDecimal.valueOf(highRev ? 550 : 600);
            case LAPTOP -> BigDecimal.valueOf(highRev ? 900 : 1000);
        };
    }
}
