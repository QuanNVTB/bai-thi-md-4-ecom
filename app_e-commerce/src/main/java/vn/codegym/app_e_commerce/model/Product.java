package vn.codegym.app_e_commerce.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "san_pham")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Column(name = "ten_san_pham")
    private String name;

    @Min(value = 1000, message = "Giá phải lớn hơn 1000")
    @Column(name = "gia_san_pham")
    private Double price;

    @Column(name = "tinh_trang_san_pham")
    private String status;

    @ManyToOne
    @JoinColumn(name = "ma_loai_sp")
    private Category category;

    public Product() {
    }

    public Product(Long id, String name, Double price, String status, Category category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.status = status;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotBlank(message = "Tên sản phẩm không được để trống") String getName() {
        return name;
    }

    public void setName(@NotBlank(message = "Tên sản phẩm không được để trống") String name) {
        this.name = name;
    }

    public @Min(value = 1000, message = "Giá phải lớn hơn 1000") Double getPrice() {
        return price;
    }

    public void setPrice(@Min(value = 1000, message = "Giá phải lớn hơn 1000") Double price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}
