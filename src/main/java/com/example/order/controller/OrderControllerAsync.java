package com.example.order.controller;

import com.example.order.entity.GenericItem;
import com.example.order.model.*;
import com.example.order.service.OrderServiceAsync;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/orders")
public class OrderControllerAsync {
    private final OrderServiceAsync orderService;

    public OrderControllerAsync(OrderServiceAsync orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/{orderId}/orderDetails")
    public CompletableFuture<ResponseEntity<?>> putOrderDetails(@PathVariable String orderId, @RequestBody OrderDetails od) {
        GenericItem item = new GenericItem();
        item.setPk(orderId);
        item.setSk("orderDetails");
        item.setOrderDetails(od);
        return orderService.putItem(item).thenApply(v -> ResponseEntity.ok(Map.of("status", "ok")));
    }

    @PostMapping("/{orderId}/shipping")
    public CompletableFuture<ResponseEntity<?>> addShipping(@PathVariable String orderId, @RequestBody Shipping s) {
        GenericItem item = new GenericItem();
        item.setPk(orderId);
        item.setSk("Shipping#" + (s.getShippingId() != null ? s.getShippingId() : java.util.UUID.randomUUID().toString()));
        item.setShipping(s);
        return orderService.putItem(item).thenApply(v -> ResponseEntity.ok(Map.of("status", "ok")));
    }

    @PostMapping("/{orderId}/payment")
    public CompletableFuture<ResponseEntity<?>> addPayment(@PathVariable String orderId, @RequestBody Payment p) {
        GenericItem item = new GenericItem();
        item.setPk(orderId);
        item.setSk("Payment#" + (p.getPaymentId() != null ? p.getPaymentId() : java.util.UUID.randomUUID().toString()));
        item.setPayment(p);
        return orderService.putItem(item).thenApply(v -> ResponseEntity.ok(Map.of("status", "ok")));
    }

    @PostMapping("/{orderId}/return")
    public CompletableFuture<ResponseEntity<?>> addReturn(@PathVariable String orderId, @RequestBody ReturnRecord r) {
        GenericItem item = new GenericItem();
        item.setPk(orderId);
        item.setSk("Return#" + (r.getReturnId() != null ? r.getReturnId() : java.util.UUID.randomUUID().toString()));
        item.setReturnRecord(r);
        return orderService.putItem(item).thenApply(v -> ResponseEntity.ok(Map.of("status", "ok")));
    }

    @PostMapping("/{orderId}/transact")
    public CompletableFuture<ResponseEntity<?>> transact(@PathVariable String orderId, @RequestBody Map<String, Object> body) {
        com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        Shipping shipping = mapper.convertValue(body.get("shipping"), Shipping.class);
        Payment payment = mapper.convertValue(body.get("payment"), Payment.class);
        return orderService.transactWriteShippingAndPayment(orderId, shipping, payment)
                .thenApply(v -> ResponseEntity.ok(Map.of("status", "transact_ok")));
    }

    @GetMapping("/{orderId}/snapshot")
    public CompletableFuture<ResponseEntity<?>> snapshot(@PathVariable String orderId) {
        return orderService.buildOrderSnapshot(orderId).thenApply(snap -> ResponseEntity.ok(snap));
    }

    @GetMapping("/{orderId}")
    public CompletableFuture<ResponseEntity<?>> getAll(@PathVariable String orderId) {
        return orderService.getAllForOrder(orderId).thenApply(list -> ResponseEntity.ok(list));
    }
}
