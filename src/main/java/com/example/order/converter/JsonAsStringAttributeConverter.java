package com.example.order.converter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import software.amazon.awssdk.enhanced.dynamodb.AttributeConverter;
import software.amazon.awssdk.enhanced.dynamodb.AttributeValueType;
import software.amazon.awssdk.enhanced.dynamodb.EnhancedType;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;

public abstract class JsonAsStringAttributeConverter<T> implements AttributeConverter<T> {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    private final TypeReference<T> typeReference;

    protected JsonAsStringAttributeConverter(TypeReference<T> typeReference) {
        this.typeReference = typeReference;
    }

    @Override
    public AttributeValue transformFrom(T input) {
        try {
            return AttributeValue.builder()
                    .s(OBJECT_MAPPER.writeValueAsString(input))
                    .build();
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Unable to serialize attribute", e);
        }
    }

    @Override
    public T transformTo(AttributeValue attributeValue) {
        try {
            if (attributeValue.s() == null) {
                return null;
            }
            return OBJECT_MAPPER.readValue(attributeValue.s(), typeReference);
        } catch (Exception e) {
            throw new IllegalStateException("Unable to deserialize attribute", e);
        }
    }

    @Override
    public EnhancedType<T> type() {
        return (EnhancedType<T>) EnhancedType.of(this.typeReference.getType());
    }

    @Override
    public AttributeValueType attributeValueType() {
        return AttributeValueType.S;
    }
}
