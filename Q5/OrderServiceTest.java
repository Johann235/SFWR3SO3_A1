package com.example.shop;

import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;

public class OrderServiceTest {

    private OrderService orderService;

    @Before
    public void setUp() {
        orderService = new OrderService();
    }

    @Test
    public void processesOrderWithNoDiscountAndCard() {
        Order order = new Order();
        order.addItem(new OrderItem("Widget", 2, 50.0));

        double total = orderService.processOrder(order, null, "card");

        assertEquals(120.0, total, 0.001);
        assertEquals(OrderStatus.PAID, order.getStatus());
    }

    @Test
    public void processesOrderWithStudentDiscount() {
        Order order = new Order();
        order.addItem(new OrderItem("Book", 1, 100.0));

        double total = orderService.processOrder(order, "STUDENT10", "paypal");

        assertEquals(108.0, total, 0.001);
        assertEquals(OrderStatus.PAID, order.getStatus());
    }

    @Test
    public void processesOrderWithBlackFridayDiscount() {
        Order order = new Order();
        order.addItem(new OrderItem("Monitor", 1, 200.0));

        double total = orderService.processOrder(order, "BLACKFRIDAY", "card");

        assertEquals(168.0, total, 0.001);
        assertEquals(OrderStatus.PAID, order.getStatus());
    }

    @Test
    public void cancelsOrderWhenPaymentMethodIsRejected() {
        Order order = new Order();
        order.addItem(new OrderItem("Keyboard", 1, 80.0));

        double total = orderService.processOrder(order, null, "crypto");

        assertEquals(0.0, total, 0.001);
        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void throwsWhenPaymentMethodIsUnknown() {
        Order order = new Order();
        order.addItem(new OrderItem("Keyboard", 1, 80.0));

        orderService.processOrder(order, null, "cash");
    }

    @Test(expected = IllegalArgumentException.class)
    public void throwsWhenDiscountCodeIsInvalid() {
        Order order = new Order();
        order.addItem(new OrderItem("Keyboard", 1, 80.0));

        orderService.processOrder(order, "INVALID", "card");
    }
}