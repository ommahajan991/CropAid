package agri.cropaid.order.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import agri.cropaid.order.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {
	List<OrderItem> findByOrderId(int orderId);
}