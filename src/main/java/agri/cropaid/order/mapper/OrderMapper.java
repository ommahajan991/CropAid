package agri.cropaid.order.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import agri.cropaid.order.dto.OrderItemResponse;
import agri.cropaid.order.dto.OrderResponse;
import agri.cropaid.order.entity.Order;
import agri.cropaid.order.entity.OrderItem;
import agri.cropaid.order.repository.OrderItemRepository;

@Component
public class OrderMapper {

    private final OrderItemRepository orderItemRepository;

    public OrderMapper(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    public OrderResponse toDto(Order order) {

        List<OrderItem> items = orderItemRepository.findByOrderId(order.getId());

        List<OrderItemResponse> itemResponses = items.stream()
                .map(this::mapItem)
                .toList();

        OrderResponse response = new OrderResponse();
        response.setOrderId(order.getId());
        response.setTotalAmount(order.getTotalAmount());
        response.setItems(itemResponses);

        return response;
    }

    private OrderItemResponse mapItem(OrderItem item) {

        OrderItemResponse dto = new OrderItemResponse();
        dto.setProductName(item.getProduct().getName());
        dto.setQuantity(item.getQuantity());
        dto.setPrice(item.getPrice());

        return dto;
    }
}
