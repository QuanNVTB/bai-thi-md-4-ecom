package vn.codegym.app_e_commerce.service.impl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.codegym.app_e_commerce.model.Order;
import vn.codegym.app_e_commerce.repository.OrderRepository;
import vn.codegym.app_e_commerce.service.OrderService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public Page<Order> findAll(Pageable pageable) {
        return orderRepository.findAll(pageable); // Trả về Page<Order> thực
    }

    @Override
    public Page<Order> findByDate(LocalDate start, LocalDate end, Pageable pageable) {
        return orderRepository.findByBuyDateBetween(start, end, pageable);
    }

    //
    @Override
    public Page<Order> findTopOrders(int limit) {
        Pageable pageable = PageRequest.of(0, limit);//lấy từ trang đầu tiên
        return orderRepository.findTopOrderByTotal(pageable);//sắp xếp theo số tiền giảm dần
    }

    @Override
    public Order findById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    @Override
    public void save(Order order) {
        orderRepository.save(order);
    }

    @Override
    public List<Order> findByDateRange(String startDateStr, String endDateStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");//DateTimeFormatter  định dạng ngày mà giờ
            LocalDate startDate = LocalDate.parse(startDateStr, formatter);
            LocalDate endDate = LocalDate.parse(endDateStr, formatter);

            if (endDate.isBefore(startDate)) {
                throw new IllegalArgumentException("Ngày kết thúc phải lớn hơn ngày bắt đầu");
            }

            return orderRepository.findByBuyDateBetween(startDate, endDate);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Ngày không đúng định dạng dd/MM/yyyy");
        }
    }

    @Override
    public List<Order> findTopByTotalPrice(int count) {
        List<Order> allOrders = orderRepository.findAll();
        allOrders.sort((o1, o2) ->
                Double.compare(o2.getQuantity() * o2.getProduct().getPrice(),
                        o1.getQuantity() * o1.getProduct().getPrice()));
        return allOrders.stream().limit(count).collect(Collectors.toList());
    }

    @Override
    public Page<Order> findByDateRange(String startDateStr, String endDateStr, Pageable pageable) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate startDate = LocalDate.parse(startDateStr, formatter);
            LocalDate endDate = LocalDate.parse(endDateStr, formatter);

            if (endDate.isBefore(startDate)) {
                throw new IllegalArgumentException("Ngày kết thúc phải lớn hơn ngày bắt đầu");
            }

            return orderRepository.findByBuyDateBetween(startDate, endDate, pageable);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Ngày không đúng định dạng dd/MM/yyyy");
        }
    }

}

