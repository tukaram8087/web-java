package org.bits.web.assignment7.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product {

    @EmbeddedId
    private ProductId pid;

    @ManyToOne
    @JoinColumn(name = "categoryId", insertable = false, updatable = false, nullable = false)
    private Category primaryCategory;

    @Column(name = "productsname")
    private String productName;

    @Column(name = "productsdescription")
    private String productDescription;

    @Column(name = "productsimageurl")
    private String productImageUrl;

    @Column(name = "productsprice")
    private float productPrice;

    public Product() {
    }

    public Product(ProductId pid, String productName, String productDescription,
                   String productImageUrl, float productPrice) {
        this.pid = pid;
        this.productName = productName;
        this.productDescription = productDescription;
        this.productImageUrl = productImageUrl;
        this.productPrice = productPrice;
    }

    public ProductId getPid() {
        return pid;
    }

    public void setPid(ProductId pid) {
        this.pid = pid;
    }

    public Category getPrimaryCategory() {
        return primaryCategory;
    }

    public void setPrimaryCategory(Category primaryCategory) {
        this.primaryCategory = primaryCategory;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public String getProductImageUrl() {
        return productImageUrl;
    }

    public void setProductImageUrl(String productImageUrl) {
        this.productImageUrl = productImageUrl;
    }

    public float getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(float productPrice) {
        this.productPrice = productPrice;
    }
}
