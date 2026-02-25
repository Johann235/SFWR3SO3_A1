package com.example.shop;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

public class PaymentValidatorTest {

    private PaymentValidator paymentValidator;

    @Before
    public void setUp() {
        paymentValidator = new PaymentValidator();
    }

    @Test
    public void acceptsCardAndPaypalCaseInsensitively() {
        assertTrue(paymentValidator.isPaymentMethodValid("CARD"));
        assertTrue(paymentValidator.isPaymentMethodValid("PayPal"));
    }

    @Test
    public void rejectsCrypto() {
        assertFalse(paymentValidator.isPaymentMethodValid("crypto"));
    }

    @Test
    public void rejectsNullPaymentMethod() {
        assertFalse(paymentValidator.isPaymentMethodValid(null));
    }

    @Test(expected = UnsupportedOperationException.class)
    public void throwsForUnknownPaymentMethod() {
        paymentValidator.isPaymentMethodValid("bank-transfer");
    }
}
