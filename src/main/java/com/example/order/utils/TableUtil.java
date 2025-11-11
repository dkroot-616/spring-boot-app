package com.example.order.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

import software.amazon.awssdk.enhanced.dynamodb.model.Page;
import software.amazon.awssdk.enhanced.dynamodb.model.PagePublisher;

public class TableUtil {
    public static <T> CompletableFuture<List<T>> collectAll(PagePublisher<T> publisher) {
        CompletableFuture<List<T>> future = new CompletableFuture<>();
        List<T> items = new ArrayList<>();

        publisher.subscribe(new Subscriber<Page<T>>() {
            @Override
            public void onSubscribe(Subscription s) {
                s.request(Long.MAX_VALUE);
            }

            @Override
            public void onNext(Page<T> page) {
                items.addAll(page.items());
            }

            @Override
            public void onError(Throwable t) {
                future.completeExceptionally(t);
            }

            @Override
            public void onComplete() {
                future.complete(items);
            }
        });

        return future;
    }
}
