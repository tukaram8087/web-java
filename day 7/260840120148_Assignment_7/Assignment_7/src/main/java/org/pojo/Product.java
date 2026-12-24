package org.pojo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product {

	@Id
	@Column(name = "productId")
	int productId;
	
	@Column(name = "categoryId")
	int categoryId;
	
	@Column(name = "productName")
	String productName;
	
	@Column(name = "price")
	float price;
	
	@ManyToOne
	@JoinColumn(name = "categoryId",insertable = false,updatable = false)
	Category primaryCategory;

	public Product()
	{
		
	
	}
	
	public Product(int productId, int categoryId, String productName, float price) {
		super();
		this.productId = productId;
		this.categoryId = categoryId;
		this.productName = productName;
		this.price = price;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public float getPrice() {
		return price;
	}

	public void setPrice(float price) {
		this.price = price;
	}
	
	
	
}
