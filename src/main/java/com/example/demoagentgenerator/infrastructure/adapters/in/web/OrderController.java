package com.example.demoagentgenerator.infrastructure.adapters.in.web;

import com.example.demoagentgenerator.application.ports.in.OrderItemCommand;
import com.example.demoagentgenerator.application.ports.in.OrderUseCase;
import com.example.demoagentgenerator.domain.model.OrderId;
import com.example.demoagentgenerator.infrastructure.adapters.in.web.dto.CreateOrderRequest;
import com.example.demoagentgenerator.infrastructure.adapters.in.web.dto.OrderResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * REST input adapter for order use cases. Depends only on OrderUseCase (input port).
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderUseCase orderUseCase;

    public OrderController(OrderUseCase orderUseCase) {
        this.orderUseCase = orderUseCase;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<OrderResponse> createOrder(@RequestBody CreateOrderRequest request) {
        List<OrderItemCommand> items = request.getItems().stream()
            .map(item -> new OrderItemCommand(
                item.getProductId(),
                item.getQuantity(),
                item.getUnitPriceAmount(),
                item.getUnitPriceCurrency()))
            .collect(Collectors.toList());
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(new OrderResponse(orderUseCase.createOrder(request.getCustomerId(), items)));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<OrderResponse> getOrder(@PathVariable UUID id) {
        return ResponseEntity.ok(new OrderResponse(orderUseCase.getOrder(new OrderId(id))));
    }

    @PatchMapping(value = "/{id}/pay", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<OrderResponse> markAsPaid(@PathVariable UUID id) {
        return ResponseEntity.ok(new OrderResponse(orderUseCase.markAsPaid(new OrderId(id))));
    }

    @PatchMapping(value = "/{id}/ship", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<OrderResponse> markAsShipped(@PathVariable UUID id) {
        return ResponseEntity.ok(new OrderResponse(orderUseCase.markAsShipped(new OrderId(id))));
    }

    @PatchMapping(value = "/{id}/cancel", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<OrderResponse> cancel(@PathVariable UUID id) {
        return ResponseEntity.ok(new OrderResponse(orderUseCase.cancel(new OrderId(id))));
    }
}
