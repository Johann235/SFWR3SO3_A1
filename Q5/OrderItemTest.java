package com.example.shop;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;
import org.junit.Test;

public class OrderItemTest {

    @Test
    public void createsItemWithValidValues() {
        OrderItem item = new OrderItem("Keyboard", 2, 49.99);
        assertEquals(2, item.getQuantity());
        assertEquals(99.98, item.getTotalPrice(), 0.001);
    }

    @Test
    public void throwsWhenQuantityIsZero() {
        try {
            OrderItem item = new OrderItem("Keyboard", 0, 49.99);
            assertEquals(0, item.getQuantity());
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            assertEquals("Quantity must be positive", expected.getMessage());
        }
    }

    @Test
    public void throwsWhenQuantityIsNegative() {
        try {
            OrderItem item = new OrderItem("Keyboard", -2, 49.99);
            assertEquals(-2, item.getQuantity());
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            assertEquals("Quantity must be positive", expected.getMessage());
        }
    }

    @Test
    public void throwsWhenUnitPriceIsNegative() {
        try {
            OrderItem item = new OrderItem("Keyboard", 1, -0.01);
            assertEquals(1, item.getQuantity());
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            assertEquals("Unit price cannot be negative", expected.getMessage());
        }
    }

    @Test
    public void computesZeroTotalForFreeItem() {
        OrderItem item = new OrderItem("Sticker", 5, 0.0);
        assertEquals(0.0, item.getTotalPrice(), 0.001);
    }
}
