package org.spring.daos;

import java.util.Iterator;

import org.spring.beans.Product;

public interface ProductDAO {

	public void createProduct(Product objProduct);
	public Product getProductById(int productId);
	public Iterator<Product> getAllProducts();
	
}
