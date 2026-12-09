package dev.tukaram.web.cart;

import dev.tukaram.web.beans.Product;
import java.util.Iterator;

public interface Cart {
	public void addCart(Product objProduct);
	public void deleteProductFromCart(Product objProduct);
	public Iterator<Product> getAllProducts();
}