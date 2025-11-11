package com.example.order.converter;

import com.example.order.model.ReturnRecord;
import com.fasterxml.jackson.core.type.TypeReference;
public class ReturnConverter extends JsonAsStringAttributeConverter<ReturnRecord> {
    public ReturnConverter(){ super(new TypeReference<>() {}); }
}
