package agri.cropaid.cart.service;

import java.util.List;
import agri.cropaid.cart.dto.AddToCartRequest;
import agri.cropaid.cart.dto.CartItemResponse;

public interface CartService {

    void addToCart(AddToCartRequest request);

    List<CartItemResponse> getCartItems(int userId);

    void removeItem(int cartItemId);

    void updateQuantity(int cartItemId, int quantity);
}
