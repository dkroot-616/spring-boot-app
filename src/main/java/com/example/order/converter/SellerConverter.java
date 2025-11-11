package com.example.order.converter;

import com.example.order.model.Seller;
import com.fasterxml.jackson.core.type.TypeReference;
public class SellerConverter extends JsonAsStringAttributeConverter<Seller> {
    public SellerConverter(){ super(new TypeReference<>() {}); }
}
