package com.example.ecommerce_system.product;

import lombok.AllArgsConstructor;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService{
    private final ProductRepo productRepo;
    @Override
    public void setProduct(ProductDto productDto) {
        Product product = new Product();
        product.setItemName(productDto.getItemName());
        product.setItemPrice(productDto.getItemPrice());
        productRepo.save(product);
    }
}
