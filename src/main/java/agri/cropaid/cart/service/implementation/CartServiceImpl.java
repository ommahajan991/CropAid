package agri.cropaid.cart.service.implementation;

import java.util.List;


import org.springframework.stereotype.Service;

import agri.cropaid.cart.dto.AddToCartRequest;
import agri.cropaid.cart.dto.CartItemResponse;
import agri.cropaid.cart.entity.Cart;
import agri.cropaid.cart.entity.CartItem;
import agri.cropaid.cart.mapper.CartMapper;
import agri.cropaid.cart.repository.CartItemRepository;
import agri.cropaid.cart.repository.CartRepository;
import agri.cropaid.cart.service.CartService;
import agri.cropaid.product.entity.Product;
import agri.cropaid.product.repository.ProductRepository;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final CartMapper cartMapper;

    public CartServiceImpl(CartRepository cartRepository,
                           CartItemRepository cartItemRepository,
                           ProductRepository productRepository,
                           CartMapper cartMapper) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
        this.cartMapper = cartMapper;
    }

    @Override
    public void addToCart(AddToCartRequest request) {

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Cart cart = cartRepository.findByUserId(request.getUserId())
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUserId(request.getUserId());
                    return cartRepository.save(newCart);
                });

        CartItem item = new CartItem();
        item.setCart(cart);
        item.setProduct(product);
        item.setQuantity(request.getQuantity());

        cartItemRepository.save(item);
    }

    @Override
    public List<CartItemResponse> getCartItems(int userId) {

        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        List<CartItem> items = cartItemRepository.findByCartId(cart.getId());

        return items.stream()
                .map(cartMapper::toDto)
                .toList();
    }

    @Override
    public void removeItem(int cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }

    @Override
    public void updateQuantity(int cartItemId, int quantity) {

        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        item.setQuantity(quantity);
        cartItemRepository.save(item);
    }
}
