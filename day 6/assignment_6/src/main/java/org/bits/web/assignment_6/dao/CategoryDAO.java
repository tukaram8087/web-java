package org.bits.web.assignment_6.dao;

import java.util.List;
import org.bits.web.assignment_6.entity.Category;

public interface CategoryDAO {
    List<Category> getAllCategories();
    Category getCategoryById(int categoryId);
}