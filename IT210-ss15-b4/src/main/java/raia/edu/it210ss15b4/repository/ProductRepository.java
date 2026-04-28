package raia.edu.it210ss15b4.repository;


import com.example.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryNameAndStatus(String categoryName, String status);
}