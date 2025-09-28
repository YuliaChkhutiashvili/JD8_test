package com.example.demo.dto;

public class PurchaseRequest {
    private String shopId;
    private String productId;
    private int quantity;

    public PurchaseRequest() {}
    public PurchaseRequest(String shopId, String productId, int quantity) {
        this.shopId = shopId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public String getShopId() { return shopId; }
    public void setShopId(String shopId) { this.shopId = shopId; }
    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
