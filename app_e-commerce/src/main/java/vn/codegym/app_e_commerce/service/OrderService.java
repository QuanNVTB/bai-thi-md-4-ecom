package vn.codegym.app_e_commerce.service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

import vn.codegym.app_e_commerce.model.Order;
public interface OrderService {
    Page<Order> findAll(Pageable pageable);

    Page<Order> findByDate(LocalDate start, LocalDate end, Pageable pageable);

    Page<Order> findTopOrders(int limit);

    Order findById(Long id);

    void save(Order order);

    //Lọc theo ngày
    List<Order> findByDateRange(String startDate, String endDate);

    //lấy tổng tiền
    List<Order> findTopByTotalPrice(int count);
    Page<Order> findByDateRange(String startDate, String endDate, Pageable pageable);
}
