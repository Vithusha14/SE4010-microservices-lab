package com.example.order_service;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private List<Map<String, Object>> orders = new ArrayList<>();
    private int idCounter = 1;

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getOrders() {
        return ResponseEntity.ok(orders);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> placeOrder(@RequestBody Map<String, Object> order) {
        order.put("id", idCounter++);
        order.put("status", "PENDING");
        orders.add(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @GetMapping("/{id}")
public ResponseEntity<?> getOrder(@PathVariable int id) {
    return orders.stream()
            .filter(o -> o.get("id").equals(id))
            .findFirst()
            .map(o -> ResponseEntity.ok((Object) o))
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body((Object) "Order not found"));
}
}