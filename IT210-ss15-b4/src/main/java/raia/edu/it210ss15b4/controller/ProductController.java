package raia.edu.it210ss15b4.controller;


import com.example.product.service.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping("/discount")
    public String updateDiscount(
            @RequestParam String category,
            @RequestParam double discount
    ) {
        int result = service.updatePrice(category, discount);
        return "Cập nhật thành công: " + result + " sản phẩm";
    }
}