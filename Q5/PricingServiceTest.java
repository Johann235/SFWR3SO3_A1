package com.example.shop;

import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;

public class PricingServiceTest {

    private PricingService pricingService;

    @Before
    public void setUp() {
        pricingService = new PricingService();
    }

    @Test
    public void subtotalOfEmptyOrderIsZero() {
        Order order = new Order();
        assertEquals(0.0, pricingService.calculateSubtotal(order), 0.001);
    }

    @Test
    public void subtotalSumsAllItemTotals() {
        Order order = new Order();
        order.addItem(new OrderItem("Mouse", 2, 25.0));
        order.addItem(new OrderItem("Pad", 1, 10.0));
        assertEquals(60.0, pricingService.calculateSubtotal(order), 0.001);
    }

    @Test
    public void taxForPositiveSubtotalIsTwentyPercent() {
        assertEquals(24.0, pricingService.calculateTax(120.0), 0.001);
    }

    @Test
    public void taxForZeroSubtotalIsZero() {
        assertEquals(0.0, pricingService.calculateTax(0.0), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void taxThrowsForNegativeSubtotal() {
        pricingService.calculateTax(-1.0);
    }
}
