package com.ecomproject.service.imp;

import com.ecomproject.dto.PageProductDTO;
import com.ecomproject.dto.ProductDTO;
import com.ecomproject.payload.ResponseData;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ProductServiceImp {
    ResponseData addProduct(MultipartFile file,
                            String title,
                            Integer categoryId,
                            Integer price,
                            String description);

    List<ProductDTO> getHomePageProducts();
    PageProductDTO pageProducts(int page);
    PageProductDTO getProductByCategoryIdAndNameAndPrice(Integer categoryId,
                                                           String title,
                                                           Integer priceFrom,
                                                           Integer priceTo,
                                                           String sortDirection,
                                                           int page);

    PageProductDTO getProductByCategoryIdAndTitleAndStatus(Integer categoryId, String title, Integer status,int page);

    ProductDTO getProductById(int id);
    ResponseData updateProduct(MultipartFile file,
                          int productId,
                          String title,
                          int categoryId,
                          Integer price,
                          String description,
                          String oldImage);
    boolean deleteProduct(int id);
    boolean restoreProduct(int id);
}
