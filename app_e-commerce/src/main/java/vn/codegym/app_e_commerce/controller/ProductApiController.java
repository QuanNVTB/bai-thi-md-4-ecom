package vn.codegym.app_e_commerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.codegym.app_e_commerce.model.Product;
import vn.codegym.app_e_commerce.repository.ProductRepository;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductApiController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/by-category/{id}")
    public List<Product> findByCategory(@PathVariable Long id) {
        return productRepository.findByCategoryId(id);
    }
}
