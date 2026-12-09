package dev.tukaram.web.cart;

public class CartItem {
	private int productId;
	private String productName;
	private double price;
	private String productImage;
	private int quantity;

	public CartItem(int productId, String productName, double price, String productImage, int quantity) {
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.productImage = productImage;
		this.quantity = quantity;
	}

	public int getProductId() {
		return productId;
	}

	public String getProductName() {
		return productName;
	}

	public double getPrice() {
		return price;
	}

	public String getProductImage() {
		return productImage;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getSubtotal() {
		return price * quantity;
	}
}