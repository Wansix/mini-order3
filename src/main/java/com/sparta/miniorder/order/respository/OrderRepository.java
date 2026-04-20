package com.sparta.miniorder.order.respository;

import com.sparta.miniorder.order.entity.Order;
import com.sparta.miniorder.product.entity.Product;import org.springframework.data.jpa.repository.JpaRepository;import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
