package agri.cropaid.product.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import agri.cropaid.product.dto.ProductDto;
import agri.cropaid.product.service.ProductService;
import org.springframework.web.bind.annotation.RequestBody;

@CrossOrigin("*")
@RestController
@RequestMapping("/products")
public class ProductController {

	private ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@GetMapping
	public List<ProductDto> getAllProducts() {
		return productService.getAllProducts();
	}

	@GetMapping("/{id}")
	public ProductDto getProductById(@PathVariable int id) {
		return productService.getProductById(id);
	}

	@PostMapping("/addproduct")
	public ProductDto addProduct(@RequestBody ProductDto productDto) {
		return productService.createProduct(productDto);
	}

	@GetMapping("/category/{category}")
	public List<ProductDto> getByCategory(@PathVariable String category) {
		return productService.getByCategory(category);
	}

	@GetMapping("/subcategory/{subCategory}")
	public List<ProductDto> getBySubCategory(@PathVariable String subCategory) {
		return productService.getBySubCategory(subCategory);
	}

	@PutMapping("/updateproduct/{id}")
	public ProductDto updateProduct(@PathVariable int id, @RequestBody ProductDto dto) {
		return productService.updateProduct(id, dto);
	}

	@DeleteMapping("/{id}")
	public void deleteProduct(@PathVariable int id) {
		productService.deleteById(id);
	}
}
