package com.example.order.converter;

import com.example.order.model.OrderDetails;
import com.fasterxml.jackson.core.type.TypeReference;

public class OrderDetailsConverter extends JsonAsStringAttributeConverter<OrderDetails> {
    public OrderDetailsConverter() {
        super(new TypeReference<>() {
        });
    }
}
