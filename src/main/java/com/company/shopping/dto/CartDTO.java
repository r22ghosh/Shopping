package com.company.shopping.dto;

import com.company.shopping.model.Product;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

public class CartDTO {

    @NotNull(message = "clientId is required")
    private Long clientId;

    @NotEmpty(message = "items must not be empty")
    @Valid
    private List<Item> items;

    private BigDecimal total; // filled by server

    public static class Item {
        @NotNull(message = "product is required")
        private Product product;

        @Min(value = 1, message = "quantity must be >= 1")
        private int quantity;

        public Product getProduct() { return product; }
        public void setProduct(Product product) { this.product = product; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }

    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }
    public List<Item> getItems() { return items; }
    public void setItems(List<Item> items) { this.items = items; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
}
