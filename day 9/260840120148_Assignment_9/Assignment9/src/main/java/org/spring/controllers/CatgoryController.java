package org.spring.controllers;

import java.util.Iterator;

import org.spring.beans.Category;
import org.spring.daos.CategoryDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CatgoryController {

	@Autowired
	CategoryDAO categorydao;
	
	@RequestMapping("/category")
	public void category(Model data)
	{
		Iterator<Category> allCategories = categorydao.getAllCategories();
		data.addAttribute("allCategories", allCategories);
	}
	
}
