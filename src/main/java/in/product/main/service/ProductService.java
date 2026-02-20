package in.product.main.service;

import java.util.List;

import in.product.main.entities.Product;

public interface ProductService {
	
	public Product saveProduct(Product product);
	
	public List<Product> getAllProducts();
	
	public Product getProductById(Long productId);
	
	public String deleteProduct(Long productId);
	
	public Product updateProduct(Product product, Long productId);

}
