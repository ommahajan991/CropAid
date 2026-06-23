package agri.cropaid.order.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderResponse {

	private int orderId;
	private double totalAmount;
	private List<OrderItemResponse> items;
}
