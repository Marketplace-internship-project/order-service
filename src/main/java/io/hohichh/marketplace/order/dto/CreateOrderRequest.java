package io.hohichh.marketplace.order.dto;

import io.hohichh.marketplace.order.dto.item.NewOrderItemDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.io.Serializable;
import java.util.List;

public record CreateOrderRequest(
        @Valid
        @NotEmpty
        List<NewOrderItemDto> items
) implements Serializable {
}
