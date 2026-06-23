package agri.cropaid.product.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import agri.cropaid.product.dto.ProductDto;
import agri.cropaid.product.entity.Product;

@Component
public class ProductMapper {

	@Autowired
	private ModelMapper mapper;

	public Product toEntity(ProductDto productDto) {
	    return mapper.map(productDto, Product.class);
	}

	public ProductDto toDto(Product product) {
		return mapper.map(product, ProductDto.class);
	}
}
