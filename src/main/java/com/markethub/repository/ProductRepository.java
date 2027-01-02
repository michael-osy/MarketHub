package com.markethub.repository;

import com.markethub.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByIdAndEnabledAndSellerProfile_EnabledAndCategory_EnabledAndSellerProfile_User_Enabled(Long id,
                                                                                                                boolean enabled,
                                                                                                                boolean sellerProfileEnabled,
                                                                                                                boolean categoryEnabled,
                                                                                                                boolean sellerProfileUserEnabled);

    List<Product> findAllByEnabledAndSellerProfile_EnabledAndCategory_EnabledAndSellerProfile_User_Enabled(boolean enabled,
                                                                                                           boolean sellerProfileEnabled,
                                                                                                           boolean categoryEnabled,
                                                                                                           boolean sellerProfileUserEnabled);


    List<Product> findAllBySellerProfileIdAndEnabledAndSellerProfile_EnabledAndCategory_EnabledAndSellerProfile_User_Enabled(Long sellerProfileId,
                                                                                                                             boolean enabled,
                                                                                                                             boolean sellerProfileEnabled,
                                                                                                                             boolean categoryEnabled,
                                                                                                                             boolean sellerProfileUserEnabled);

    List<Product> findAllByCategoryIdAndEnabledAndSellerProfile_EnabledAndCategory_EnabledAndSellerProfile_User_Enabled(Long categoryId,
                                                                                                                        boolean enabled,
                                                                                                                        boolean sellerProfileEnabled,
                                                                                                                        boolean categoryEnabled,
                                                                                                                        boolean sellerProfileUserEnabled);

    List<Product> findAllBySellerProfile_User_IdAndSellerProfile_EnabledAndSellerProfile_User_Enabled(Long sellerProfileUserId,
                                                                                                      boolean sellerProfileEnabled,
                                                                                                      boolean sellerProfileUserEnabled);

    Optional<Product> findByIdAndSellerProfile_User_IdAndSellerProfile_EnabledAndSellerProfile_User_Enabled(Long id,
                                                                                                       Long userId,
                                                                                                       boolean sellerProfileEnabled,
                                                                                                       boolean sellerProfileUserEnabled);

    Optional<Product> findByIdAndSellerProfile_EnabledAndSellerProfile_User_EnabledAndCategory_Enabled(Long id,
                                                                                                       boolean sellerProfileEnabled,
                                                                                                       boolean sellerProfileUserEnabled,
                                                                                                       boolean categoryEnabled);

}
