package agri.cropaid.product.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDto {

	private String name;
	private double price;
	private int stock;
	private String brand;
	private String description;
	private String imageUrl;
	private String category;
	private String subCategory;
}
