package in.ankit.repositories;
import org.springframework.data.jpa.repository.JpaRepository;

import in.ankit.models.OrderDetail;

import java.util.List;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {
    List<OrderDetail> findByOrderId(Long orderId);
}
