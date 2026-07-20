package com.springenkel.course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.springenkel.course.entities.pk.OrderItemPK;
import com.springenkel.course.entities.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPK>{

}
