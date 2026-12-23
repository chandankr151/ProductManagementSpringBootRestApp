package com.chandan.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chandan.dto.ProductDto;
import com.chandan.dto.ProductResponse;
import com.chandan.service.ProductService;

@RestController
@RequestMapping(path = "/api")
public class ProductRestController {

	private final ProductService productService;

	public ProductRestController(ProductService productService) {
		this.productService = productService;
	}

	@PostMapping(path = "/save")
	public ResponseEntity<String> saveProduct(@RequestBody ProductDto productDto) {

		Boolean flag = productService.saveProduct(productDto);
		if (Boolean.TRUE.equals(flag)) {
			return ResponseEntity.status(HttpStatus.CREATED).body("Product saved successfully");
		}

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Product could not saved.\nSomething went wrong!");
	}

	@GetMapping(path = "/getAll")
	public ResponseEntity<List<ProductDto>> getAllProduct() {

		List<ProductDto> allProduct = productService.getAllProduct();
		return ResponseEntity.ok(allProduct);
	}

	@GetMapping(path = "/getById/{productId}")
	public ResponseEntity<ProductDto> getProductById(@PathVariable(name = "productId") Integer productId) {
		ProductDto productById = productService.getProductById(productId);
		if (productById == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(productById);
	}

	@DeleteMapping(path = "/delete")
	public ResponseEntity<?> deleteProductById(@RequestParam(name = "productId") Integer productId) {

		Boolean flag = productService.deleteProductById(productId);
		if (Boolean.TRUE.equals(flag)) {
			return ResponseEntity.ok("Product deleted successfully");
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found or could not be deleted");
		}
	}

	@GetMapping(path = "/paginatedProduct")
	public ResponseEntity<?> getProductsPaginate(@RequestParam(name = "pageNo", defaultValue = "0") Integer pageNo,
			@RequestParam(name = "pageSize") Integer pageSize,
			@RequestParam(name = "sortBy", defaultValue = "price") String sortBy,
			@RequestParam(name = "sortDir", defaultValue = "asc") String sortDir) {
		

			ProductResponse productResponse = null;

//			String name = null;
//			name.toUpperCase();
			
			try {
				
				productResponse = productService.getProductWithPagination(pageNo, pageSize, sortBy, sortDir);
				if (ObjectUtils.isEmpty(productResponse)) {
					return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No Content Available");
				} else {
					return ResponseEntity.status(HttpStatus.OK).body(productResponse);
				}
			} catch (Exception ex) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body("Internal Server Error has occured");
			}
	}
}