package agri.cropaid.cart.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddToCartRequest {

    private int productId;
    private int quantity;
    private int userId;
}
