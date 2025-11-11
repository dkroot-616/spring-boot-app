package com.example.order.converter;

import com.example.order.model.Payment;
import com.fasterxml.jackson.core.type.TypeReference;
public class PaymentConverter extends JsonAsStringAttributeConverter<Payment> {
    public PaymentConverter(){ super(new TypeReference<>() {}); }
}

