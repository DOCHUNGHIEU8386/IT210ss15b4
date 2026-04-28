package raia.edu.it210ss15b4.service;


import com.example.product.entity.Product;
import com.example.product.exception.InvalidDiscountException;
import com.example.product.exception.NotFoundProductException;
import com.example.product.repository.ProductRepository;
import com.example.product.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public int updatePrice(String categoryName, double discountPercentage) {

        // =========================
        // BẪY 1: discount âm hoặc >100
        // =========================
        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new InvalidDiscountException(
                    "Discount không hợp lệ: phải từ 0 đến 100"
            );
        }

        // =========================
        // GIẢI PHÁP 2 (CHỌN): UPDATE trực tiếp DB
        // =========================
        int updatedRows = repository.updatePriceByCategory(categoryName, discountPercentage);

        // =========================
        // BẪY 2: danh mục rỗng
        // =========================
        if (updatedRows == 0) {
            throw new NotFoundProductException(
                    "Không tìm thấy sản phẩm nào để cập nhật"
            );
        }

        return updatedRows;
    }
}