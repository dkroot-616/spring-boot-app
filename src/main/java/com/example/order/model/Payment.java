package com.example.order.model;

public class Payment {
    private String paymentId;
    private String paymentMethod;
    private Double amount;
    private String status;

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String v) {
        this.paymentId = v;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String v) {
        this.paymentMethod = v;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double v) {
        this.amount = v;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String v) {
        this.status = v;
    }
}