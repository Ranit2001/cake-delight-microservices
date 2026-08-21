package com.cakedelight.order.repositories;

import com.cakedelight.order.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepositories extends JpaRepository<Order, Long> {
}
