package auca.ac.rw.restfullApiAssignment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import auca.ac.rw.restfullApiAssignment.modal.ecommerce.Product;




@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(String categoryString);

    List<Product> findBrand(String brand);

    List<Product> findByPriceAndBrand(Double price, String brand);

    List<Product> findByNameStartsWith(String name);
    
    
}
