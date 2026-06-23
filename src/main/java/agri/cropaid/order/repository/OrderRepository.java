package agri.cropaid.order.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import agri.cropaid.order.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer> {
	List<Order> findByUserId(int userId);
}
