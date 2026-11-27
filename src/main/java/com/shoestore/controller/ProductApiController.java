package com.shoestore.controller;

import com.shoestore.dto.request.ProductFilterRequest;
import com.shoestore.dto.response.ProductDetailResponse;
import com.shoestore.dto.response.ProductSummaryResponse;
import com.shoestore.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

/**
 * REST API đọc nhanh danh sách & chi tiết sản phẩm (hỗ trợ test Postman / mở rộng ReactJS).
 */
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductApiController {

    private final ProductService productService;

    @GetMapping
    public Page<ProductSummaryResponse> searchProducts(ProductFilterRequest filter) {
        return productService.searchAndFilter(filter);
    }

    @GetMapping("/{id}")
    public ProductDetailResponse getProductDetail(@PathVariable Long id) {
        return productService.getDetail(id);
    }
}
