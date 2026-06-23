package agri.cropaid.cart.mapper;

import org.springframework.stereotype.Component;

import agri.cropaid.cart.dto.CartItemResponse;
import agri.cropaid.cart.entity.CartItem;

@Component
public class CartMapper {

    public CartItemResponse toDto(CartItem item) {

        CartItemResponse dto = new CartItemResponse();

        dto.setProductId(item.getProduct().getId());
        dto.setProductName(item.getProduct().getName());
        dto.setPrice(item.getProduct().getPrice());
        dto.setQuantity(item.getQuantity());

        dto.setTotalPrice(item.getProduct().getPrice() * item.getQuantity());

        return dto;
    }
}
