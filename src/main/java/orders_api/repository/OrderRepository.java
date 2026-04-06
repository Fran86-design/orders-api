package orders_api.repository;

import orders_api.model.Order;
import orders_api.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByCustomerName(String customerName);
    List<Order> findByStatus(OrderStatus status);
}
