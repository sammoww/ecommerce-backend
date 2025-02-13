package com.example.ecommerce_system.product;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/API/V1")
public class ProductController {
    private final ProductRepo productRepo;
    private final ProductService productService;
    @GetMapping("/Products")
    List<Product> getProducts(){
        return productRepo.findAll();
    }

    @PostMapping("/Products")
    void putProducts(@RequestBody ProductDto productDto){
        productService.setProduct(productDto);
    }
}
