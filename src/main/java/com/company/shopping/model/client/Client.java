package com.company.shopping.model.client;

public abstract class Client {
    private final Long id;

    protected Client(Long id) { this.id = id; }

    public Long getId() { return id; }
}
