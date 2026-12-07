package com.ecommerce.model;

import java.util.Objects;

public class OrderDetail {
    private int id;
    private double prix;
    private int quantite;
    private int orderId;
    private int productId;

    public OrderDetail() {
    }

    public OrderDetail(int id, double prix, int quantite, int orderId, int productId) {
        this.id = id;
        this.prix = prix;
        this.quantite = quantite;
        this.orderId = orderId;
        this.productId = productId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderDetail that = (OrderDetail) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "OrderDetail{" +
                "id=" + id +
                ", prix=" + prix +
                ", quantite=" + quantite +
                ", orderId=" + orderId +
                ", productId=" + productId +
                '}';
    }
}
