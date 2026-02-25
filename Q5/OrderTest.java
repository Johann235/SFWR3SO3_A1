package com.example.shop;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class OrderTest {

    @Test
    public void newOrderStartsCreatedAndEmpty() {
        Order order = new Order();
        assertEquals(OrderStatus.CREATED, order.getStatus());
        assertTrue(order.getItems().isEmpty());
    }

    @Test
    public void canAddItemsWhileOrderIsCreated() {
        Order order = new Order();
        order.addItem(new OrderItem("Pen", 3, 2.0));
        order.addItem(new OrderItem("Notebook", 1, 5.0));
        assertEquals(2, order.getItems().size());
    }

    @Test(expected = IllegalStateException.class)
    public void cannotAddItemsAfterOrderBecomesPaid() {
        Order order = new Order();
        order.addItem(new OrderItem("Headphones", 1, 100.0));

        OrderService orderService = new OrderService();
        orderService.processOrder(order, null, "card");

        order.addItem(new OrderItem("Cable", 1, 10.0));
    }

    @Test(expected = IllegalStateException.class)
    public void cannotAddItemsAfterOrderBecomesCancelled() {
        Order order = new Order();
        order.addItem(new OrderItem("Headphones", 1, 100.0));

        OrderService orderService = new OrderService();
        orderService.processOrder(order, null, "crypto");

        order.addItem(new OrderItem("Cable", 1, 10.0));
    }
}
