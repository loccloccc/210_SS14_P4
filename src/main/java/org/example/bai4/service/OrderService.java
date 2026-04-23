package org.example.bai4.service;

import org.example.bai4.model.Order;
import org.example.bai4.model.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class OrderService {

    private final SessionFactory sessionFactory;

    public OrderService(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }


    public String checkout(Long productId, int quantity) {

        Session session = sessionFactory.getCurrentSession();

        Product product = session.get(Product.class, productId);
        if (product == null) {
            return "Không có sản phẩm";
        }

        if (product.getStock() < quantity) {
            return "Hết hàng";
        }

        product.setStock(product.getStock() - quantity);

        Order order = new Order();
        order.setProductId(productId);
        order.setQuantity(quantity);
        order.setStatus("PENDING");
        order.setExpiredTime(LocalDateTime.now().plusMinutes(15));

        session.save(order);

        return "Đã giữ hàng";
    }

    public void releaseExpiredOrders() {

        Session session = sessionFactory.getCurrentSession();

        List<Order> orders = session.createQuery(
                "FROM Order o WHERE o.status = 'PENDING' AND o.expiredTime < CURRENT_TIMESTAMP",
                Order.class
        ).getResultList();

        for (Order order : orders) {

            Product product = session.get(Product.class, order.getProductId());

            if (product != null) {
                product.setStock(product.getStock() + order.getQuantity());
            }

            order.setStatus("CANCELLED");
        }
    }
}