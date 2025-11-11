package com.example.order.bootstrap;

import com.example.order.entity.GenericItem;
import com.example.order.model.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.enhanced.dynamodb.*;
import software.amazon.awssdk.enhanced.dynamodb.model.*;
import software.amazon.awssdk.services.dynamodb.model.ProvisionedThroughput;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class DataBootstrap implements CommandLineRunner {
    private final DynamoDbEnhancedAsyncClient enhancedAsyncClient;

    public DataBootstrap(DynamoDbEnhancedAsyncClient enhancedAsyncClient) {
        this.enhancedAsyncClient = enhancedAsyncClient;
    }

    @Override
    public void run(String... args) throws Exception {
        String tableName = "order-table";
        DynamoDbAsyncTable table = enhancedAsyncClient.table(tableName, TableSchema.fromBean(GenericItem.class));
        try {
            CreateTableEnhancedRequest ctr = CreateTableEnhancedRequest.builder()
                    .provisionedThroughput(ProvisionedThroughput.builder().readCapacityUnits(5L).writeCapacityUnits(5L).build())
                    .build();
            table.createTable(ctr).join();
            log.info("Created table {}", tableName);
        } catch (Exception e) {
            log.info("Table may already exist: {}", e.getMessage());
        }
        String orderId = "200caeb6-908d-45ad-bfe8-c20096d88774";
        GenericItem order = new GenericItem();
        // Order details
        OrderDetails od = new OrderDetails();
        od.setCustomerName("Alice");
        od.setOrderTotal(199.99);
        od.setBillingAddress("123 Main St");
        od.setShippingAddress("456 Park Ave");
        od.setStatus("PLACED");
        order.setPk(orderId);
        order.setSk("orderDetails");
        order.setOrderDetails(od);
        table.putItem(order).join();
        // Shipping
        Shipping s = new Shipping();
        s.setShippingId("s-1");
        s.setCarrier("UPS");
        s.setTrackingNumber("1Z999");
        s.setShippingStatus("IN_TRANSIT");
        s.setDeliveryDate("2025-11-15");
        GenericItem ship = new GenericItem();
        ship.setPk(orderId);
        ship.setSk("Shipping#s-1");
        ship.setShipping(s);
        table.putItem(ship).join();
        // Payment
        Payment p = new Payment();
        p.setPaymentId("p-1");
        p.setPaymentMethod("CREDIT_CARD");
        p.setAmount(199.99);
        p.setStatus("CAPTURED");
        GenericItem pay = new GenericItem();
        pay.setPk(orderId);
        pay.setSk("Payment#p-1");
        pay.setPayment(p);
        table.putItem(pay).join();
        // Seller
        Seller se = new Seller();
        se.setSellerId("se-1");
        se.setSellerName("BestSeller");
        se.setContact("seller@example.com");
        se.setRating(4.9);
        GenericItem seller = new GenericItem();
        seller.setPk(orderId);
        seller.setSk("Seller#se-1");
        seller.setSeller(se);
        table.putItem(seller).join();
        // Returns
        ReturnRecord rr = new ReturnRecord();
        rr.setReturnId("r-1");
        rr.setReason("Damaged");
        rr.setRefundAmount(199.99);
        rr.setProcessedDate("2025-11-16");
        GenericItem ret = new GenericItem();
        ret.setPk(orderId);
        ret.setSk("Return#r-1");
        ret.setReturnRecord(rr);
        table.putItem(ret).join();
        log.info("Seeded sample data for {}", orderId);
    }
}
