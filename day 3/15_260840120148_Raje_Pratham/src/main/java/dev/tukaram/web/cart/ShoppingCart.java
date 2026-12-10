package dev.tukaram.web.cart;

import dev.tukaram.web.beans.Product;
import java.util.ArrayList;
import java.util.Iterator;

public class ShoppingCart implements Cart {
	ArrayList<Product> cartItems = new ArrayList<>();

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