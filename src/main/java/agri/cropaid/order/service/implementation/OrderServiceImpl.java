package agri.cropaid.order.service.implementation;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import agri.cropaid.cart.entity.Cart;
import agri.cropaid.cart.entity.CartItem;
import agri.cropaid.cart.repository.CartItemRepository;
import agri.cropaid.cart.repository.CartRepository;
import agri.cropaid.order.dto.OrderResponse;
import agri.cropaid.order.entity.Order;
import agri.cropaid.order.entity.OrderItem;
import agri.cropaid.order.mapper.OrderMapper;
import agri.cropaid.order.repository.OrderItemRepository;
import agri.cropaid.order.repository.OrderRepository;
import agri.cropaid.order.service.OrderService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

	private final CartRepository cartRepository;
	private final CartItemRepository cartItemRepository;
	private final OrderRepository orderRepository;
	private final OrderItemRepository orderItemRepository;
	private final OrderMapper orderMapper;
	
	@Override
	public void placeOrder(int userId) {

		// 1. Find cart
		Cart cart = cartRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("Cart not found"));

		// 2. Get cart items
		List<CartItem> cartItems = cartItemRepository.findByCartId(cart.getId());

		if (cartItems.isEmpty()) {
			throw new RuntimeException("Cart is empty");
		}

		// 3. Create order
		Order order = new Order();
		order.setUserId(userId);
		order.setOrderDate(LocalDateTime.now());

		order = orderRepository.save(order);

		double totalAmount = 0;

		// 4. Create order items
		for (CartItem item : cartItems) {

			OrderItem orderItem = new OrderItem();
			orderItem.setOrder(order);
			orderItem.setProduct(item.getProduct());
			orderItem.setQuantity(item.getQuantity());
			orderItem.setPrice(item.getProduct().getPrice());

			totalAmount += item.getQuantity() * item.getProduct().getPrice();

			orderItemRepository.save(orderItem);
		}

		// 5. Update total amount
		order.setTotalAmount(totalAmount);
		orderRepository.save(order);

		// 6. Clear cart
		cartItemRepository.deleteAll(cartItems);
	}

	@Override
	public List<OrderResponse> getOrders(int userId) {

		List<Order> orders = orderRepository.findByUserId(userId);

		return orders.stream().map(orderMapper::toDto).toList();
	}
}
