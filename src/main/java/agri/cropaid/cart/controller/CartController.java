package agri.cropaid.cart.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import agri.cropaid.cart.dto.AddToCartRequest;
import agri.cropaid.cart.dto.CartItemResponse;
import agri.cropaid.cart.service.CartService;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Add product to cart
    @PostMapping("/add")
    public String addToCart(@RequestBody AddToCartRequest request) {
        cartService.addToCart(request);
        return "Product added to cart";
    }

    // Get cart items by userId
    @GetMapping("/{userId}")
    public List<CartItemResponse> getCartItems(@PathVariable int userId) {
        return cartService.getCartItems(userId);
    }

    // Remove item from cart
    @DeleteMapping("/{cartItemId}")
    public String removeItem(@PathVariable int cartItemId) {
        cartService.removeItem(cartItemId);
        return "Item removed from cart";
    }

    // Update quantity
    @PutMapping("/update/{cartItemId}/{quantity}")
    public String updateQuantity(@PathVariable int cartItemId,
                                 @PathVariable int quantity) {
        cartService.updateQuantity(cartItemId, quantity);
        return "Quantity updated";
    }
}
