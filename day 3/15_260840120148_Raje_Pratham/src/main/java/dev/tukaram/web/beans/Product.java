package dev.tukaram.web.beans;

import java.io.Serializable;

public class Product implements Serializable {
	private static final long serialVersionUID = 1L;
	int categoryId;
	int productId;
	float price;

	public Product() {
	}

	public Product(int categoryId, int productId, float price) {
		super();
		this.categoryId = categoryId;
		this.productId = productId;
		this.price = price;
	}

	public int getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public float getPrice() {
		return price;
	}

	public void setPrice(float price) {
		this.price = price;
	}
}