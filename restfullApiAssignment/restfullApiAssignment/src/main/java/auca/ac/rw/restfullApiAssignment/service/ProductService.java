package auca.ac.rw.restfullApiAssignment.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import auca.ac.rw.restfullApiAssignment.modal.ecommerce.Product;
import auca.ac.rw.restfullApiAssignment.repository.ProductRepository;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;


    public String addNewProduct(Product product) {
      Optional<Product> existProduct = productRepository.findById(product.getId());
      if(existProduct.isPresent()) {
        return "Product with id " + product.getId() + " already exists";
      }else{
              productRepository.save(product);

        return "Product added successfully";
      }
    }

    public List<Product> getAllProducts() {
      return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
      return productRepository.findById(id);
    }

    public String updateProduct(Long id, Product updated) {
      Optional<Product> existing = productRepository.findById(id);
      if (!existing.isPresent()) {
        return "Product with id " + id + " not found";
      }

      Product p = existing.get();
      p.setName(updated.getName());
      p.setDescription(updated.getDescription());
      p.setPrice(updated.getPrice());
      p.setCategory(updated.getCategory());
      p.setStockQuantity(updated.getStockQuantity());
      p.setBrand(updated.getBrand());

      productRepository.save(p);
      return "Product updated successfully";
    }

    public String deleteProduct(Long id) {
      Optional<Product> existing = productRepository.findById(id);
      if (!existing.isPresent()) {
        return "Product with id " + id + " not found";
      }
      productRepository.deleteById(id);
      return "Product deleted successfully";
    }

    
   
}
