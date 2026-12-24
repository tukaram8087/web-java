package org.bits.web.assignment7.cart;

import java.lang.reflect.Constructor;
import jakarta.servlet.ServletContext;

public class CartFactory {

    public static Cart getInstance(ServletContext application) {
        try {
            String cartClass = application.getInitParameter("cartClass");
            Class<?> refCart = Class.forName(cartClass);
            Constructor<?> defaultCtor = refCart.getConstructor();
            return (Cart) defaultCtor.newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Unable to create Cart object", e);
        }
    }
}
