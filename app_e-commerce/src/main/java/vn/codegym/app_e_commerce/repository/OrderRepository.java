package vn.codegym.app_e_commerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import vn.codegym.app_e_commerce.model.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import java.time.LocalDate;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    // Yêu cầu 2: lọc theo ngày
    Page<Order> findByBuyDateBetween(
            LocalDate start,
            LocalDate end,
            Pageable pageable
    );

    // Yêu cầu 3: top đơn hàng tổng tiền cao nhất
    @Query("""
        SELECT o FROM Order o
        ORDER BY (o.product.price * o.quantity) DESC
    """)
    Page<Order> findTopOrderByTotal(Pageable pageable);

    List<Order> findByBuyDateBetween(LocalDate startDate, LocalDate endDate);

}
