package com.example.ss05001.model;

public class OrderDetail {
    private Dish dish;
    private int quantity;
    private double subtotal;
    private double tax;
    private double total;

    public OrderDetail() {}

    public OrderDetail(Dish dish, int quantity, double subtotal, double tax, double total) {
        this.dish = dish;
        this.quantity = quantity;
        this.subtotal = subtotal;
        this.tax = tax;
        this.total = total;
    }

    public Dish getDish() {
        return dish;
    }

    public void setDish(Dish dish) {
        this.dish = dish;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
