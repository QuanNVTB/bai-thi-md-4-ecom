package vn.codegym.app_e_commerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.codegym.app_e_commerce.model.Category;


public interface CategoryRepository extends JpaRepository<Category, Long> {
}
