package in.ankit.repositories;
import org.springframework.data.jpa.repository.JpaRepository;

import in.ankit.models.ProductImage;

import java.util.List;

public interface ProductImageRepository extends JpaRepository<ProductImage, Long> {
    List<ProductImage> findByProductId(Long productId);
}
