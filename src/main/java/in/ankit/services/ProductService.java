package in.ankit.services;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import in.ankit.dto.ProductDTO;
import in.ankit.dto.ProductImageDTO;
import in.ankit.models.Product;
import in.ankit.models.ProductImage;
import in.ankit.responses.ProductResponse;

import java.util.List;

public interface ProductService {
    Product createProduct(ProductDTO productDTO) throws Exception;

    Product getProductById(Long id) throws Exception;

//    Page<ProductResponse> getAllProducts(String keyword,
//                                         Long categoryId,
//                                         PageRequest pageRequest);

    Page<ProductResponse> getAllProducts(String keyword,
                                         Long categoryId,
                                         PageRequest pageRequest,
                                         String sortField,
                                         String sortDirection);

    Product updateProduct(Long id, ProductDTO productDTO) throws Exception;

    void deleteProduct(Long id);

    boolean existsProduct(String name);

    ProductImage createProductImage(Long productId,
                                    ProductImageDTO productImageDTO);

    Product getDetailProducts(long productId) throws Exception;

    List<Product> findProductsByIds(List<Long> productIds);

}
