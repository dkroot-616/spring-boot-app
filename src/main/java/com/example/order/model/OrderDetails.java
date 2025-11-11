package com.example.order.model;

public class OrderDetails {
    private String customerName;
    private Double orderTotal;
    private String billingAddress;
    private String shippingAddress;
    private String status;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String s) {
        this.customerName = s;
    }

    public Double getOrderTotal() {
        return orderTotal;
    }

    public void setOrderTotal(Double d) {
        this.orderTotal = d;
    }

    public String getBillingAddress() {
        return billingAddress;
    }

    public void setBillingAddress(String s) {
        this.billingAddress = s;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String s) {
        this.shippingAddress = s;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String s) {
        this.status = s;
    }
}