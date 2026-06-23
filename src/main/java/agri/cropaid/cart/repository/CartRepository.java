package agri.cropaid.cart.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import agri.cropaid.cart.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, Integer> {

    Optional<Cart> findByUserId(int userId);
}
