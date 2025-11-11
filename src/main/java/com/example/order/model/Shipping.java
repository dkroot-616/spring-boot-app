package com.example.order.model;

public class Shipping {
    private String shippingId;
    private String carrier;
    private String trackingNumber;
    private String shippingStatus;
    private String deliveryDate;

    public String getShippingId() {
        return shippingId;
    }

    public void setShippingId(String s) {
        this.shippingId = s;
    }

    public String getCarrier() {
        return carrier;
    }

    public void setCarrier(String s) {
        this.carrier = s;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String s) {
        this.trackingNumber = s;
    }

    public String getShippingStatus() {
        return shippingStatus;
    }

    public void setShippingStatus(String s) {
        this.shippingStatus = s;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(String s) {
        this.deliveryDate = s;
    }
}
