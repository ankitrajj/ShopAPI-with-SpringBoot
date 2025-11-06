package in.ankit.services;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import in.ankit.dto.OrderDTO;
import in.ankit.models.Order;
import in.ankit.responses.OrderResponse;

import java.util.List;

public interface OrderService {
    Order createOrder(OrderDTO orderDTO) throws Exception;

    Order getOrderById(Long id);

    Order updateOrder(Long id, OrderDTO orderDTO);

    void deleteOrder(Long id);

    List<Order> findByUserId(Long userId);

    Page<OrderResponse> findByKeyword(String keyword, Pageable pageable);
}
