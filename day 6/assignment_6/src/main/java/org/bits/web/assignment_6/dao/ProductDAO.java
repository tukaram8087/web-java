package org.bits.web.assignment_6.dao;

import java.util.List;
import org.bits.web.assignment_6.entity.Product;
import org.bits.web.assignment_6.entity.ProductId;

public interface ProductDAO {
    List<Product> getAllProducts();
    List<Product> getProductsByCategoryId(int categoryId);
    Product getProductById(ProductId id);
}