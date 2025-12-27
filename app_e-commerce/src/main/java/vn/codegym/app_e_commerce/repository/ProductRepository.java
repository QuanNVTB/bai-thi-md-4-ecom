package vn.codegym.app_e_commerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.codegym.app_e_commerce.model.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryId(Long categoryId);
}
