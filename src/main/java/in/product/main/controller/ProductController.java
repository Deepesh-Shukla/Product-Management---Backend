package in.product.main.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.product.main.repository.ProductRepository;
import in.product.main.service.ProductService;
import in.product.main.entities.Product;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {
	
	private final ProductService prodService;
	
	@PostMapping("/saveProduct")
	public ResponseEntity<Product> saveProduct(@RequestBody Product product){
		return ResponseEntity.status(HttpStatus.CREATED).body(prodService.saveProduct(product));
	}
	
	@GetMapping()
	public ResponseEntity<List<Product>> getAllProducts(){
		return ResponseEntity.status(HttpStatus.OK).body(prodService.getAllProducts());
	}
	
	@GetMapping("/{productId}")
	public ResponseEntity<Product> getProductById(@PathVariable Long productId){
		return ResponseEntity.status(HttpStatus.OK).body(prodService.getProductById(productId));
	}
	
	@DeleteMapping("/delete/{productId}")
	public void deleteProduct(@PathVariable Long productId){
		prodService.deleteProduct(productId);
	}
	
	@PutMapping("/updateProduct/{productId}")
	public ResponseEntity<Product> updateProduct(@RequestBody Product product, @PathVariable Long productId){
		return ResponseEntity.status(HttpStatus.OK).body(prodService.updateProduct(product, productId));
	}
}
