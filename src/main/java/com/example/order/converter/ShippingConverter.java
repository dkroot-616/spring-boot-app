package com.example.order.converter;

import com.example.order.model.Shipping;
import com.fasterxml.jackson.core.type.TypeReference;
public class ShippingConverter extends JsonAsStringAttributeConverter<Shipping> {
    public ShippingConverter(){ super(new TypeReference<>() {}); }
}