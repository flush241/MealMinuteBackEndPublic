package com.example.demo.controller;

import java.io.IOException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.model.IngredientBean;
import com.example.demo.service.IngredientService;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@CrossOrigin
public class IngredientController {

	@Autowired
	private IngredientService ingreService;

	@PostMapping("/ingredient/info")
	public IngredientBean addIngredient(@RequestPart String ingredientJson,
			@RequestPart("imageFile") MultipartFile imageFile) throws IOException  {
		
		// new ObjectMapper().readValue(ingredientJson, IngredientBean.class) 
		// 是一个用于将 JSON 字符串转换为 Java 对象的操作。这个操作涉及到 Jackson 库的 ObjectMapper 类。
		// ObjectMapper 是 Jackson 库中的一个核心类，用于处理 JSON 数据。它提供了将 Java 对象与 JSON 数据相互转换的功能。
		// ObjectMapper 可以将 JSON 字符串解析为 Java 对象，也可以将 Java 对象序列化为 JSON 字符串。
		
		// readValue 方法是 ObjectMapper 类中的一个方法，它用于将 JSON 字符串转换为 Java 对象。
		IngredientBean ingredient = new ObjectMapper().readValue(ingredientJson,  IngredientBean.class);
		// readValue(String content, Class<T> valueType) throws IOException
		// content：这是要转换的 JSON 字符串。
		// valueType：这是要将 JSON 转换成的目标 Java 类的类型。
		
		return ingreService.saveIngredient(ingredient, imageFile);
	}
	
//	@PostMapping("/ingredient/info")
//	public IngredientBean addIngredient(@RequestPart IngredientBean ingredient,
//			@RequestPart("imageFile") MultipartFile imageFile) {
//		return ingreService.saveIngredient(ingredient, imageFile);
//	}

	@GetMapping("/ingredient/info/{id}")
	public IngredientBean showIngreInfo(@PathVariable Integer id) {
		return ingreService.findById(id);
	}

	@GetMapping("/ingredient/info")
	public List<IngredientBean> showAllIngre() {
		return ingreService.findAll();
	}

	@PutMapping("/ingredient/info")
	public String editIngre(@RequestPart String ingredientJson,
			@RequestPart("imageFile") MultipartFile imageFile) throws IOException {
		
		IngredientBean ingredient = new ObjectMapper().readValue(ingredientJson,  IngredientBean.class);
		
		boolean newInfo = ingreService.updateInfo(ingredient,imageFile);

		if (newInfo) {
			return "update success";
		}
		return "update failed";
	}

	@DeleteMapping("/ingredient/info/{id}")
	public String deleteIngreInfo(@PathVariable Integer id) {
		IngredientBean ingre = ingreService.findById(id);

		if (ingre != null) {
			ingreService.deleteIngreById(id);
			return "delete success";
		}
		return "delete failed";

	}

	// 依分類搜尋食材
	@GetMapping("/ingredient/info/category")
	public List<IngredientBean> showIngreByCategory(@RequestParam String category){
		return ingreService.findByCategory(category);
	}

	@GetMapping("/ingredient/info/commend")
	public List<IngredientBean> showRecommend(){
		return ingreService.findIngreByRecommend();
	}


}
