package com.example.order.model;

public class Seller {
    private String sellerId;
    private String sellerName;
    private String contact;
    private Double rating;

    public String getSellerId() {
        return sellerId;
    }

    public void setSellerId(String v) {
        this.sellerId = v;
    }

    public String getSellerName() {
        return sellerName;
    }

    public void setSellerName(String v) {
        this.sellerName = v;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String v) {
        this.contact = v;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double v) {
        this.rating = v;
    }
}
