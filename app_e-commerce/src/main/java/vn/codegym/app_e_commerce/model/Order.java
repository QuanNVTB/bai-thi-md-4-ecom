package vn.codegym.app_e_commerce.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "don_hang")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Ngày mua không được để trống")
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    @Column(name = "ngay_mua")
    private LocalDate buyDate;

    @Min(value = 1, message = "Số lượng phải là số nguyên dương")
    @Column(name = "so_luong")
    private Integer quantity;

    @ManyToOne
    @JoinColumn(name = "ma_sp")
    private Product product;

    // ===== TỔNG TIỀN (KHÔNG LƯU DB) =====
    @Transient
    public Double getTotalPrice() {
        return product.getPrice() * quantity;
    }

    public Order() {
    }

    public Order(Long id, LocalDate buyDate, Integer quantity, Product product) {
        this.id = id;
        this.buyDate = buyDate;
        this.quantity = quantity;
        this.product = product;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotNull(message = "Ngày mua không được để trống") LocalDate getBuyDate() {
        return buyDate;
    }

    public void setBuyDate(@NotNull(message = "Ngày mua không được để trống") LocalDate buyDate) {
        this.buyDate = buyDate;
    }

    public @Min(value = 1, message = "Số lượng phải là số nguyên dương") Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(@Min(value = 1, message = "Số lượng phải là số nguyên dương") Integer quantity) {
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}
