package org.bits.web.assignment7.cart;

import java.util.Iterator;
import org.bits.web.assignment7.entity.Product;

public interface Cart {
    void addCart(Product objProduct);
    void deleteProductFromCart(Product objProduct);
    Iterator<Product> getAllProducts();
}
