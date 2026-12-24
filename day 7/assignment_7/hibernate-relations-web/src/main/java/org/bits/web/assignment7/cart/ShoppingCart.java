package org.bits.web.assignment7.cart;

import java.util.ArrayList;
import java.util.Iterator;
import org.bits.web.assignment7.entity.Product;

public class ShoppingCart implements Cart {

    private final ArrayList<Product> cartItems = new ArrayList<>();

    @Override
    public void addCart(Product objProduct) {
        cartItems.add(objProduct);
    }

    @Override
    public void deleteProductFromCart(Product objProduct) {
        cartItems.remove(objProduct);
    }

    @Override
    public Iterator<Product> getAllProducts() {
        return cartItems.iterator();
    }
}
