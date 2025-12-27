package vn.codegym.app_e_commerce.config;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import vn.codegym.app_e_commerce.model.Category;
import vn.codegym.app_e_commerce.model.Product;
import vn.codegym.app_e_commerce.model.Order;
import vn.codegym.app_e_commerce.repository.CategoryRepository;
import vn.codegym.app_e_commerce.repository.ProductRepository;
import vn.codegym.app_e_commerce.repository.OrderRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initData(
            CategoryRepository categoryRepo,
            ProductRepository productRepo,
            OrderRepository orderRepo
    ) {
        return args -> {
            // --- Tạo Category ---
            Category cat1 = new Category(null, "Điện thoại");
            Category cat2 = new Category(null, "Laptop");
            categoryRepo.save(cat1);
            categoryRepo.save(cat2);

            // --- Tạo Product ---
            Product p1 = new Product(null, "iPhone 14", 30000000.0, "Mới", cat1);
            Product p2 = new Product(null, "Samsung Galaxy S23", 25000000.0, "Mới", cat1);
            Product p3 = new Product(null, "MacBook Pro", 55000000.0, "Mới", cat2);
            Product p4 = new Product(null, "Dell XPS 13", 40000000.0, "Mới", cat2);
            productRepo.saveAll(List.of(p1, p2, p3, p4));

            // --- Tạo Order ---
            List<Order> orders = new ArrayList<>();
            orders.add(new Order(null, LocalDate.now().minusDays(10), 1, p1));
            orders.add(new Order(null, LocalDate.now().minusDays(9), 2, p2));
            orders.add(new Order(null, LocalDate.now().minusDays(8), 1, p3));
            orders.add(new Order(null, LocalDate.now().minusDays(7), 3, p4));
            orders.add(new Order(null, LocalDate.now().minusDays(6), 1, p1));
            orders.add(new Order(null, LocalDate.now().minusDays(5), 2, p2));
            orders.add(new Order(null, LocalDate.now().minusDays(4), 1, p3));
            orders.add(new Order(null, LocalDate.now().minusDays(3), 3, p4));
            orders.add(new Order(null, LocalDate.now().minusDays(2), 1, p1));
            orders.add(new Order(null, LocalDate.now().minusDays(1), 2, p2));

            orderRepo.saveAll(orders);

            System.out.println("Initialized 10 orders with products and categories!");
        };
    }
}
