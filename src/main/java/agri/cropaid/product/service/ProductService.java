package agri.cropaid.product.service;

import java.util.List;

import agri.cropaid.product.dto.ProductDto;

public interface ProductService {

	public List<ProductDto> getAllProducts();

	public ProductDto getProductById(int id);

	public ProductDto createProduct(ProductDto productDto);

	public ProductDto updateProduct(int id, ProductDto productDto);

	public void deleteById(int id);

	List<ProductDto> getBySubCategory(String subCategory);

	List<ProductDto> getByCategory(String category);
}
