package org.spring.mainclasses;

import java.util.Iterator;
import java.util.Scanner;

import org.spring.beans.Category;
import org.spring.beans.Product;
import org.spring.configurator.AppConfigurator;
import org.spring.daos.CategoryDAO;
import org.spring.daos.ProductDAO;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

	public static void main(String[] args) {
		
		try (AnnotationConfigApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfigurator.class);
				Scanner sc = new Scanner(System.in)) 
		{
//			Category objCategory = applicationContext.getBean(Category.class);
//			
//			System.out.println("Enter Id : ");
//			objCategory.setCategoryId(sc.nextInt());
//			
//			System.out.println("Enter Name : ");
//			objCategory.setCategoryName(sc.next());
//			
//			System.out.println("Enter Description : ");
//			objCategory.setDescription(sc.nextLine());
//			
//			CategoryDAO categorydao = applicationContext.getBean(CategoryDAO.class);
//			categorydao.createCategory(objCategory);
//			Iterator<Category> allCategories = categorydao.getAllCategories();
//			allCategories.forEachRemaining(System.out::println);
			
			Product objProduct = applicationContext.getBean(Product.class);
			
			System.out.println("Enter Product Id : ");
			objProduct.setProductId(sc.nextInt());
			
			System.out.println("Enter Category Id : ");
			objProduct.setCategoryId(sc.nextInt());
			
			System.out.println("Enter Product Name : ");
			objProduct.setProductName(sc.next());
			
			System.out.println("Enter Product Price : ");
			objProduct.setPrice(sc.nextFloat());
			
			ProductDAO productdao = applicationContext.getBean(ProductDAO.class);
			productdao.createProduct(objProduct);
			
			Iterator<Product> allProducts = productdao.getAllProducts();
			allProducts.forEachRemaining(System.out::println);
		}
		
		
	}
	
}
