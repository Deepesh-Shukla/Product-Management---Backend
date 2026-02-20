package in.product.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.product.main.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
