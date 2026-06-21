package com.flashsale.product.controller;

import com.flashsale.common.dto.Result;
import com.flashsale.common.entity.Product;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/product")
public class ProductController {
    private static final Map<Long, Product> productMap = new ConcurrentHashMap<>();
    static {
        Product p1 = new Product(); p1.setId(1L); p1.setName("iPhone 15 Pro Max");
        p1.setDescription("Apple A17 Pro芯片 256GB"); p1.setPrice(new BigDecimal("9999"));
        p1.setStock(100); p1.setImage("https://via.placeholder.com/200");
        Product p2 = new Product(); p2.setId(2L); p2.setName("MacBook Air M3");
        p2.setDescription("Apple M3芯片 16GB 512GB"); p2.setPrice(new BigDecimal("12999"));
        p2.setStock(50); p2.setImage("https://via.placeholder.com/200");
        Product p3 = new Product(); p3.setId(3L); p3.setName("AirPods Pro 2");
        p3.setDescription("主动降噪 自适应音频"); p3.setPrice(new BigDecimal("1899"));
        p3.setStock(200); p3.setImage("https://via.placeholder.com/200");
        productMap.put(1L, p1); productMap.put(2L, p2); productMap.put(3L, p3);
    }
    @GetMapping("/list")
    public Result<Map<Long, Product>> list() {
        return Result.success(productMap);
    }
    @GetMapping("/{id}")
    public Result<Product> getById(@PathVariable Long id) {
        Product p = productMap.get(id);
        if (p == null) return Result.error("商品不存在");
        return Result.success(p);
    }
}
