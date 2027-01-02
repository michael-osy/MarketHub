package com.markethub.service;

import com.markethub.dto.ProductManagementResponse;
import com.markethub.dto.ProductRequest;
import com.markethub.dto.ProductResponse;
import com.markethub.entity.Category;
import com.markethub.entity.Product;
import com.markethub.entity.SellerProfile;
import com.markethub.entity.User;
import com.markethub.exception.*;
import com.markethub.mapper.ProductMapper;
import com.markethub.repository.CategoryRepository;
import com.markethub.repository.ProductRepository;
import com.markethub.repository.SellerProfileRepository;
import com.markethub.repository.UserRepository;
import com.markethub.security.CustomUserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class ProductService {

    private final ProductRepository pRepository;

    private final CategoryRepository cRepository;

    private final SellerProfileRepository sRepository;

    private final UserRepository uRepository;

    private final ProductMapper mapper;

    public ProductService(ProductRepository repository, CategoryRepository cRepository, SellerProfileRepository sRepository, UserRepository uRepository, ProductMapper mapper) {
        this.pRepository = repository;
        this.cRepository = cRepository;
        this.sRepository = sRepository;
        this.uRepository = uRepository;
        this.mapper = mapper;
    }

    //Public API:
    @Transactional(readOnly = true)
    public ProductResponse getEnabledProduct(Long id){
        Product product = pRepository
                .findByIdAndEnabledAndSellerProfile_EnabledAndCategory_EnabledAndSellerProfile_User_Enabled(
                        id,
                        true,
                        true,
                        true,
                        true)
                .orElseThrow(() -> new ProductNotFoundException("Product with id: "+ id +" was not found"));

        return mapper.toResponse(product);
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getAllEnabledProducts() {
        List<Product> products = pRepository
                .findAllByEnabledAndSellerProfile_EnabledAndCategory_EnabledAndSellerProfile_User_Enabled(
                true,
                true,
                true,
                true);
        return mapper.toResponseList(products);

    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getAllEnabledProductsByCategory(Long id) {
        List<Product> products = pRepository
                .findAllByCategoryIdAndEnabledAndSellerProfile_EnabledAndCategory_EnabledAndSellerProfile_User_Enabled(
                        id,
                        true,
                        true,
                        true,
                        true);
        return mapper.toResponseList(products);
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getAllEnabledProductsBySellerProfile(Long id) {
        List<Product> products = pRepository
                .findAllBySellerProfileIdAndEnabledAndSellerProfile_EnabledAndCategory_EnabledAndSellerProfile_User_Enabled(id,
                        true,
                        true,
                        true,
                        true);
        return mapper.toResponseList(products);
    }

    //Seller Management:
    @Transactional(readOnly = true)
    public List<ProductManagementResponse> getAllProductsFromCurrentSeller(CustomUserDetails userDetails) {
        Long userId = userDetails.getUserId();
        User user = uRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with id: "+ userId +" was not found"));
        if(!user.getRolesNames().contains("SELLER")){
            throw new ProductAccessDeniedException("User with id: " + userId + " has no access to seller endpoint");
        }

        return mapper.toManagementResponseList(pRepository.findAllBySellerProfile_User_IdAndSellerProfile_EnabledAndSellerProfile_User_Enabled(userDetails.getUserId(),
                true,
                true));
    }

    @Transactional(readOnly = true)
    public ProductManagementResponse getProductFromCurrentSeller(CustomUserDetails userDetails, Long productId) {
        Long userId = userDetails.getUserId();
        User user = uRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with id: "+ userId +" was not found"));
        if(!user.getRolesNames().contains("SELLER")){
            throw new ProductAccessDeniedException("User with id: " + userId + " has no access to this product");
        }

        return mapper.toManagementResponse(pRepository
                .findByIdAndSellerProfile_User_IdAndSellerProfile_EnabledAndSellerProfile_User_Enabled(
                        productId,
                        userDetails.getUserId(),
                        true,
                        true)
                .orElseThrow(() -> new ProductNotFoundException("Product with id: "+ productId +" was not found")));
    }

    @Transactional
    public ProductManagementResponse createProduct(ProductRequest request, CustomUserDetails userDetails) {
        Long userId = userDetails.getUserId();
        User user = uRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with id: "+ userId +" was not found"));
        if(!user.getRolesNames().contains("SELLER")){
            throw new ProductAccessDeniedException("User with id: " + userId + " has no access to this product");
        }

        Long categoryId = request.getCategoryId();
        Category category = cRepository.findByIdAndEnabled(categoryId, true)
                .orElseThrow(() -> new CategoryNotFoundException("Category with id: "+ categoryId +" was not found"));

        SellerProfile seller = sRepository.findSellerProfileByUserAndEnabled(user, true)
                .orElseThrow(() -> new SellerProfileNotFoundException("Seller profile was not found for the current user"));

        Product product = mapper.toEntity(request);
        product.setSellerProfile(seller);
        product.setCategory(category);

        pRepository.save(product);

        return mapper.toManagementResponse(product);
    }

    @Transactional
    public ProductManagementResponse updateProductAsSeller(ProductRequest request, Long productId, CustomUserDetails userDetails) {
        Long userId = userDetails.getUserId();
        User user = uRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with id: "+ userId +" was not found"));
        if(!user.getRolesNames().contains("SELLER")){
            throw new ProductAccessDeniedException("User with id: " + userId + " has no access to this product");
        }
        Product product = pRepository
                .findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product with id: "+ productId +" was not found"));

        Long productSellerId = product.getSellerProfile().getId();
        Long requestSellerId = sRepository.findSellerProfileByUserAndEnabled(user, true)
                .orElseThrow(() -> new SellerProfileNotFoundException("User with id: "+ userId +" has no seller profile"))
                .getId();
        if(!Objects.equals(productSellerId, requestSellerId)){
            throw new ProductAccessDeniedException("User with id: "+ userId +" has no access to this product");
        }

        product = mapper.toExistentEntity(request, product);

        Long categoryId = request.getCategoryId();
        Category category = cRepository.findByIdAndEnabled(categoryId, true)
                .orElseThrow(() -> new CategoryNotFoundException("Category with id: "+ categoryId +" was not found"));
        product.setCategory(category);

        return mapper.toManagementResponse(product);
    }

    @Transactional
    public void deleteProductAsSeller(Long productId, CustomUserDetails userDetails) {
        Long userId = userDetails.getUserId();
        User user = uRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with id: "+ userId +" was not found"));
        if(!user.getRolesNames().contains("SELLER")){
            throw new ProductAccessDeniedException("User with id: " + userId + " has no access to this product");
        }

        Product product = pRepository
                .findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product with id: "+ productId +" was not found"));

        Long productSellerId = product.getSellerProfile().getId();
        Long requestSellerId = sRepository.findSellerProfileByUserAndEnabled(user, true)
                .orElseThrow(() -> new SellerProfileNotFoundException("User with id: "+ userId +" has no seller profile"))
                .getId();
        if(!Objects.equals(productSellerId, requestSellerId)){
            throw new ProductAccessDeniedException("User with id: "+ userId +" has no access to this product");
        }
        product.setEnabled(false);
        product.setUpdatedAt(OffsetDateTime.now());
    }


    //Admin Management
    @Transactional
    public ProductManagementResponse updateProductAsAdmin(ProductRequest request, Long productId, CustomUserDetails userDetails) {
        Long userId = userDetails.getUserId();
        User user = uRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with id: "+ userId +" was not found"));

        if(!user.getRolesNames().contains("ADMIN")){
            throw new ProductAccessDeniedException("User with id: " + userId + " has no access to this product");
        }

        Product product = pRepository
                .findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product with id: "+ productId +" was not found"));

        product = mapper.toExistentEntity(request, product);

        Long categoryId = request.getCategoryId();
        Category category = cRepository.findByIdAndEnabled(categoryId, true)
                .orElseThrow(() -> new CategoryNotFoundException("Category with id: "+ categoryId +" was not found"));
        product.setCategory(category);

        return mapper.toManagementResponse(product);
    }

    @Transactional(readOnly = true)
    public List<ProductManagementResponse> getAllProductsForAdmin(CustomUserDetails userDetails) {
        Long userId = userDetails.getUserId();
        User user = uRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with id: "+ userId +" was not found"));
        if(user.getRolesNames().contains("ADMIN")) {
            return mapper.toManagementResponseList(pRepository.findAll());
        } else {
            throw new ProductAccessDeniedException("User with id: " + userId + " has no access to this product");
        }
    }

    @Transactional(readOnly = true)
    public ProductManagementResponse getProductForAdmin(CustomUserDetails userDetails, Long productId) {
        Long userId = userDetails.getUserId();
        User user = uRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with id: "+ userId +" was not found"));
        if(user.getRolesNames().contains("ADMIN")) {
            return mapper.toManagementResponse(pRepository.findById(productId)
                    .orElseThrow(() -> new ProductNotFoundException("Product with id: "+ productId +" was not found")));
        } else {
            throw new ProductAccessDeniedException("User with id: " + userId + " has no access to this product");
        }
    }

    @Transactional
    public void deleteProductAsAdmin(Long productId, CustomUserDetails userDetails) {
        Long userId = userDetails.getUserId();
        User user = uRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with id: "+ userId +" was not found"));

        if(!user.getRolesNames().contains("ADMIN")){
            throw new ProductAccessDeniedException("User with id: " + userId + " has no access to this product");
        }
        Product product = pRepository
                .findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product with id: "+ productId +" was not found"));


        product.setEnabled(false);
        product.setUpdatedAt(OffsetDateTime.now());
    }


    @Transactional
    public ProductManagementResponse restoreProduct(Long productId, CustomUserDetails userDetails) {
        Long userId = userDetails.getUserId();
        User user = uRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with id: "+ userId +" was not found"));

        if(!user.getRolesNames().contains("ADMIN")){
            throw new ProductAccessDeniedException("User with id: " + userId + " has no access to this product");
        }

        Product product = pRepository
                .findByIdAndSellerProfile_EnabledAndSellerProfile_User_EnabledAndCategory_Enabled(
                        productId,
                        true,
                        true,
                        true)
                .orElseThrow(() -> new ProductNotFoundException("Product with id: "+ productId +" was not found"));
        if(product.getEnabled()){
            throw new ProductAlreadyActivatedException("Product with id: "+ productId +" is not deactivated");
        }

        product.setEnabled(true);
        product.setUpdatedAt(OffsetDateTime.now());
        return mapper.toManagementResponse(product);
    }
}
