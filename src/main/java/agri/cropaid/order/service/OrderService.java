package agri.cropaid.order.service;

import java.util.List;

import agri.cropaid.order.dto.OrderResponse;

public interface OrderService {

	void placeOrder(int userId);

    List<OrderResponse> getOrders(int userId);

}
