package org.bits.web.assignment_6.entity;

import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class ProductId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "categoryId")
    private int categoryId;

    @Column(name = "productsId")
    private int productId;

    public ProductId() {
        super();
    }

    public ProductId(int categoryId, int productId) {
        super();
        this.categoryId = categoryId;
        this.productId = productId;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProductId)) {
            return false;
        }
        ProductId that = (ProductId) o;
        return categoryId == that.categoryId && productId == that.productId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(categoryId, productId);
    }
}