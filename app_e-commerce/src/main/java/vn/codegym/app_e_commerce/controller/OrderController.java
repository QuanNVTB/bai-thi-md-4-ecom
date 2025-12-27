package vn.codegym.app_e_commerce.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import vn.codegym.app_e_commerce.model.Order;
import vn.codegym.app_e_commerce.repository.CategoryRepository;
import vn.codegym.app_e_commerce.repository.ProductRepository;
import vn.codegym.app_e_commerce.service.OrderService;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    // Yêu cầu 1 + phân trang
    @GetMapping
    public String listOrders(@RequestParam(defaultValue = "0") int page, Model model) {
        Pageable pageable = PageRequest.of(page, 5);
        Page<Order> orders = orderService.findAll(pageable);
        model.addAttribute("orders", orders);
        model.addAttribute("currentPage", page);
        return "order/list";
    }

    // Yêu cầu 2: lọc theo ngày
    @GetMapping("/filter")
    public String filterOrders(
            @RequestParam String startDate,
            @RequestParam String endDate,
            Model model) {
        List<Order> filteredOrders = orderService.findByDateRange(startDate, endDate);
        model.addAttribute("orders", new PageImpl<>(filteredOrders));
        return "order/list";
    }

    // Yêu cầu 3: top đơn hàng
    @PostMapping("/top")
    public String topOrders(@RequestParam int limit, Model model) {
        Page<Order> orders = orderService.findTopOrders(limit);
        model.addAttribute("orders", orders);
        model.addAttribute("currentPage", 0);
        return "order/list";
    }



    // Yêu cầu 5: chuyen trang edit
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Order order = orderService.findById(id);

        model.addAttribute("order", order);
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("products", productRepository.findAll());

        return "order/edit"; // 👉 edit.html
    }


    @PostMapping("/update/{id}")
    public String updateOrder(
            @PathVariable Long id,
            @Valid @ModelAttribute("order") Order order,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("categories", categoryRepository.findAll());
            model.addAttribute("products", productRepository.findAll());
            return "order/edit";
        }

        order.setId(id); // đảm bảo đúng ID
        orderService.save(order);

        return "redirect:/orders";
    }

//Phân trang khi tìm kiếm
    @GetMapping("/orders/filter")
    public String filterOrders(
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        Pageable pageable = PageRequest.of(page, 5, Sort.by("buyDate").descending());
        Page<Order> orders = orderService.findByDateRange(startDate, endDate, pageable);

        model.addAttribute("orders", orders);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        return "order/list";
    }
}
