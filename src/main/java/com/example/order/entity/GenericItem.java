package com.example.order.entity;

import com.example.order.model.*;
import com.example.order.converter.*;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;

@DynamoDbBean
public class GenericItem {
    private String pk;
    private String sk;
    private OrderDetails orderDetails;
    private Shipping shipping;
    private Payment payment;
    private Seller seller;
    private ReturnRecord returnRecord;

    @DynamoDbPartitionKey
    @DynamoDbAttribute("PK")
    public String getPk() {
        return pk;
    }

    public void setPk(String pk) {
        this.pk = pk;
    }

    @DynamoDbSortKey
    @DynamoDbAttribute("SK")
    public String getSk() {
        return sk;
    }

    public void setSk(String sk) {
        this.sk = sk;
    }

    @DynamoDbConvertedBy(OrderDetailsConverter.class)
    @DynamoDbAttribute("OrderDetails")
    public OrderDetails getOrderDetails() {
        return orderDetails;
    }

    public void setOrderDetails(OrderDetails od) {
        this.orderDetails = od;
    }

    @DynamoDbConvertedBy(ShippingConverter.class)
    @DynamoDbAttribute("Shipping")
    public Shipping getShipping() {
        return shipping;
    }

    public void setShipping(Shipping s) {
        this.shipping = s;
    }

    @DynamoDbConvertedBy(PaymentConverter.class)
    @DynamoDbAttribute("Payment")
    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment p) {
        this.payment = p;
    }

    @DynamoDbConvertedBy(SellerConverter.class)
    @DynamoDbAttribute("Seller")
    public Seller getSeller() {
        return seller;
    }

    public void setSeller(Seller s) {
        this.seller = s;
    }

    @DynamoDbConvertedBy(ReturnConverter.class)
    @DynamoDbAttribute("Return")
    public ReturnRecord getReturnRecord() {
        return returnRecord;
    }

    public void setReturnRecord(ReturnRecord r) {
        this.returnRecord = r;
    }
}
