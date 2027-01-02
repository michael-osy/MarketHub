package com.markethub.controller;


import com.markethub.dto.ProductManagementResponse;
import com.markethub.dto.ProductRequest;
import com.markethub.dto.ProductResponse;
import com.markethub.security.CustomUserDetails;
import com.markethub.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }


    //Public API:

    @GetMapping("/products")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> showAllPublicProducts() {
        return service.getAllEnabledProducts();
    }

    @GetMapping("/products/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductResponse showPublicProduct(@PathVariable("id") Long id) {
        return service.getEnabledProduct(id);
    }

    @GetMapping("/categories/{id}/products")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> showAllPublicProductsByCategory(@PathVariable("id") Long id) {
        return service.getAllEnabledProductsByCategory(id);
    }

    @GetMapping("/sellers/{id}/products")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> showAllPublicProductsBySeller(@PathVariable("id") Long id) {
        return service.getAllEnabledProductsBySellerProfile(id);
    }


    //Seller Management:

    @GetMapping("/seller/products")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductManagementResponse> showProductsFromCurrentSeller(@AuthenticationPrincipal CustomUserDetails userDetails) {
        return service.getAllProductsFromCurrentSeller(userDetails);
    }

    @GetMapping("/seller/products/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductManagementResponse showProductFromCurrentSeller(@AuthenticationPrincipal CustomUserDetails userDetails,
                                                                  @PathVariable("id") Long id) {
        return service.getProductFromCurrentSeller(userDetails, id);
    }

    @PostMapping("/seller/products")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductManagementResponse createProduct(@Valid @RequestBody ProductRequest request,
                                                   @AuthenticationPrincipal CustomUserDetails userDetails) {
        return service.createProduct(request, userDetails);
    }

    @PutMapping("/seller/products/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductManagementResponse updateProductAsSeller(@Valid @RequestBody ProductRequest request,
                                                           @PathVariable("id") Long id,
                                                           @AuthenticationPrincipal CustomUserDetails userDetails) {
        return service.updateProductAsSeller(request, id, userDetails);
    }

    @DeleteMapping("/seller/products/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProductAsSeller(@PathVariable("id") Long id,
                                      @AuthenticationPrincipal CustomUserDetails userDetails) {
        service.deleteProductAsSeller(id, userDetails);
    }


    //Admin Management:

    @GetMapping("/admin/products")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductManagementResponse> showAllProductsForAdmin(@AuthenticationPrincipal CustomUserDetails userDetails) {
        return service.getAllProductsForAdmin(userDetails);
    }

    @GetMapping("/admin/products/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductManagementResponse showProductForAdmin(@AuthenticationPrincipal CustomUserDetails userDetails,
                                                         @PathVariable("id") Long id) {
        return service.getProductForAdmin(userDetails, id);
    }

    @PutMapping("/admin/products/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductManagementResponse updateProductAsAdmin(@Valid @RequestBody ProductRequest request,
                                                          @PathVariable("id") Long id,
                                                          @AuthenticationPrincipal CustomUserDetails userDetails) {
        return service.updateProductAsAdmin(request, id, userDetails);
    }

    @DeleteMapping("/admin/products/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProductAsAdmin(@PathVariable("id") Long id,
                                     @AuthenticationPrincipal CustomUserDetails userDetails) {
        service.deleteProductAsAdmin(id, userDetails);
    }

    @PatchMapping("/admin/products/{id}/restore")
    @ResponseStatus(HttpStatus.OK)
    public ProductManagementResponse restoreProductAsAdmin(@PathVariable("id") Long id,
                                                           @AuthenticationPrincipal CustomUserDetails userDetails) {
        return service.restoreProduct(id, userDetails);
    }
}
