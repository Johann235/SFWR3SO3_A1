package com.example.shop;

import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;

public class DiscountServiceTest {

    private DiscountService discountService;

    @Before
    public void setUp() {
        discountService = new DiscountService();
    }

    @Test
    public void returnsOriginalSubtotalForNullCode() {
        assertEquals(150.0, discountService.applyDiscount(150.0, null), 0.001);
    }

    @Test
    public void returnsOriginalSubtotalForBlankCode() {
        assertEquals(150.0, discountService.applyDiscount(150.0, "   "), 0.001);
    }

    @Test
    public void appliesStudentDiscountCaseInsensitively() {
        assertEquals(90.0, discountService.applyDiscount(100.0, "student10"), 0.001);
    }

    @Test
    public void appliesBlackFridayDiscount() {
        assertEquals(70.0, discountService.applyDiscount(100.0, "BLACKFRIDAY"), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void throwsForExplicitInvalidCode() {
        discountService.applyDiscount(100.0, "INVALID");
    }

    @Test
    public void returnsOriginalSubtotalForUnknownCode() {
        assertEquals(100.0, discountService.applyDiscount(100.0, "SPRING25"), 0.001);
    }
}