package com.company.shopping.repo;

import com.company.shopping.model.client.IndividualClient;
import com.company.shopping.model.client.ProfessionalClient;
import com.company.shopping.model.client.Client;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class ClientRepository {
    private final Map<Long, Client> store = new HashMap<>();

    public ClientRepository() {
        store.put(1L, new IndividualClient(1L, "John", "Doe"));
        store.put(2L, new ProfessionalClient(2L, "TechCorp", "VAT-IT-123", "BR-999", 5_000_000L));
        store.put(3L, new ProfessionalClient(3L, "MegaCorp", null, "BR-1000", 20_000_000L));
    }

    public Optional<Client> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public void save(Client c) { store.put(c.getId(), c); }
}
