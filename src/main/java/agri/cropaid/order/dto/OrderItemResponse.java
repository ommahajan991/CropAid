package agri.cropaid.order.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItemResponse {

	private String productName;
	private int quantity;
	private double price;
}