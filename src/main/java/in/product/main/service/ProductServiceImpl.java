package in.product.main.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.product.main.entities.Product;
import in.product.main.repository.ProductRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor

@Service
public class ProductServiceImpl implements ProductService{
	
	private final ProductRepository prodRepo;

	@Override
	public Product saveProduct(Product product) {
		// TODO Auto-generated method stub
		return prodRepo.save(product);
	}

	@Override
	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return prodRepo.findAll();
	}

	@Override
	public Product getProductById(Long productId) {
		// TODO Auto-generated method stub
		return prodRepo.findById(productId).orElseThrow(() -> new RuntimeException("Product not found with this given id"));
	}

	@Override
	public String deleteProduct(Long productId) {
		// TODO Auto-generated method stub
		Product product = prodRepo.findById(productId).orElseThrow(() -> new RuntimeException("Product not found with this given id"));
		if(product != null) {
			prodRepo.deleteById(productId);
			return "Product Deleted Successfully";
		}
		return "Something went Wrong";
	}

	@Override
	public Product updateProduct(Product product, Long productId) {
		// TODO Auto-generated method stub
		Product product1 = prodRepo.findById(productId).orElseThrow(() -> new RuntimeException("Product not found with this given id"));
		if(product1 != null) {
			product1.setProductName(product.getProductName());
			product1.setDescription(product.getDescription());
			product1.setPrice(product.getPrice());
			product1.setStatus(product.getStatus());
		}
		return prodRepo.save(product1);
	}
}
