package org.spring.daos;

import java.util.Iterator;

import org.spring.beans.Category;

public interface CategoryDAO {

	public void createCategory(Category objCategory);
	public Category getCategoryById(int categoryId);
	public Iterator<Category> getAllCategories();
}
