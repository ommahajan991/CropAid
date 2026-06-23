package agri.cropaid.cart.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import agri.cropaid.cart.entity.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Integer> {

    List<CartItem> findByCartId(int cartId);
}
