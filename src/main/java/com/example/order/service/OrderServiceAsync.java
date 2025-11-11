package com.example.order.service;

import com.example.order.entity.GenericItem;
import com.example.order.model.Payment;
import com.example.order.model.Shipping;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.enhanced.dynamodb.*;
import software.amazon.awssdk.enhanced.dynamodb.model.*;
import java.util.*;
import java.util.concurrent.CompletableFuture;

import static com.example.order.utils.TableUtil.collectAll;

@Service
public class OrderServiceAsync {
    private final DynamoDbEnhancedAsyncClient enhancedAsyncClient;
    private final String tableName = "order-table";

    public OrderServiceAsync(DynamoDbEnhancedAsyncClient enhancedAsyncClient) {
        this.enhancedAsyncClient = enhancedAsyncClient;
    }

    public CompletableFuture<Void> putItem(GenericItem item) {
        DynamoDbAsyncTable<GenericItem> table = enhancedAsyncClient.table(tableName, TableSchema.fromBean(GenericItem.class));
        return table.putItem(item);
    }

    public CompletableFuture<List<GenericItem>> getAllForOrder(String orderId) {
        DynamoDbAsyncTable<GenericItem> table =
                enhancedAsyncClient.table(tableName, TableSchema.fromBean(GenericItem.class));
        QueryConditional qc = QueryConditional.keyEqualTo(Key.builder().partitionValue(orderId).build());
        return collectAll(table.query(r -> r.queryConditional(qc)));
    }

    public CompletableFuture<Map<String, Object>> buildOrderSnapshot(String orderId) {
        return getAllForOrder(orderId).thenApply(items -> {
            Map<String, Object> snapshot = new HashMap<>();
            List<Object> returns = new ArrayList<>();
            List<Object> shippings = new ArrayList<>();
            List<Object> payments = new ArrayList<>();
            for (GenericItem gi : items) {
                String sk = gi.getSk();
                if ("orderDetails".equals(sk) && gi.getOrderDetails() != null)
                    snapshot.put("orderDetails", gi.getOrderDetails());
                else if (sk != null && sk.startsWith("Return#") && gi.getReturnRecord() != null)
                    returns.add(gi.getReturnRecord());
                else if (sk != null && sk.startsWith("Shipping#") && gi.getShipping() != null)
                    shippings.add(gi.getShipping());
                else if (sk != null && sk.startsWith("Payment#") && gi.getPayment() != null)
                    payments.add(gi.getPayment());
                else if (sk != null && sk.startsWith("Seller#") && gi.getSeller() != null)
                    snapshot.put("seller", gi.getSeller());
            }
            snapshot.put("returns", returns);
            snapshot.put("shippings", shippings);
            snapshot.put("payments", payments);
            return snapshot;
        });
    }

    public CompletableFuture<Void> transactWriteShippingAndPayment(String orderId, Shipping shipping, Payment payment) {
        DynamoDbAsyncTable<GenericItem> table = enhancedAsyncClient.table(tableName, TableSchema.fromBean(GenericItem.class));

        GenericItem shipItem = new GenericItem();
        shipItem.setPk(orderId);
        shipItem.setSk("Shipping#" + (shipping.getShippingId() != null ? shipping.getShippingId() : UUID.randomUUID().toString()));
        shipItem.setShipping(shipping);

        GenericItem payItem = new GenericItem();
        payItem.setPk(orderId);
        payItem.setSk("Payment#" + (payment.getPaymentId() != null ? payment.getPaymentId() : UUID.randomUUID().toString()));
        payItem.setPayment(payment);

        TransactWriteItemsEnhancedRequest txn = TransactWriteItemsEnhancedRequest.builder()
                .addPutItem(table, shipItem)
                .addPutItem(table, payItem)
                .build();

        return enhancedAsyncClient.transactWriteItems(txn);
    }
}