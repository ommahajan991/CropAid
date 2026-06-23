package agri.cropaid.product.service.implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import agri.cropaid.product.dto.ProductDto;
import agri.cropaid.product.entity.Product;
import agri.cropaid.product.mapper.ProductMapper;
import agri.cropaid.product.repository.ProductRepository;
import agri.cropaid.product.service.ProductService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

	@Autowired
	private final ProductRepository productRepository;
	private final ProductMapper mapper;

	@Override
	public List<ProductDto> getAllProducts() {
		List<Product> product = productRepository.findAll();
		return product.stream().map(mapper::toDto).toList();
	}

	@Override
	public ProductDto getProductById(int id) {
		Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product Not Find"));
		return mapper.toDto(product);
	}

	@Override
	public ProductDto createProduct(ProductDto productDto) {
		Product product = productRepository.save(mapper.toEntity(productDto));
		return mapper.toDto(product);
	}

	@Override
	public ProductDto updateProduct(int id, ProductDto productDto) {
		Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product Not Find"));

		product.setName(productDto.getName());
		product.setBrand(productDto.getBrand());
		product.setPrice(productDto.getPrice());
		product.setDescription(productDto.getDescription());
		product.setStock(productDto.getStock());
		product.setImageUrl(productDto.getImageUrl());

		Product updproduct = productRepository.save(product);
		return mapper.toDto(updproduct);
	}

	@Override
	public void deleteById(int id) {
		productRepository.deleteById(id);
	}

	@Override
	public List<ProductDto> getBySubCategory(String subCategory) {

		List<Product> products = productRepository.findBySubCategory(subCategory);

		return products.stream().map(mapper::toDto).toList();
	}

	@Override
	public List<ProductDto> getByCategory(String category) {

		List<Product> products = productRepository.findByCategory(category);

		return products.stream().map(mapper::toDto).toList();
	}

}
