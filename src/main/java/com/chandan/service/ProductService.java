package com.chandan.service;

import java.util.List;

import com.chandan.dto.ProductDto;
import com.chandan.model.Product;

public interface ProductService {

	Boolean saveProduct(ProductDto productDto);

	List<ProductDto> getAllProduct();

	ProductDto getProductById(Integer productId);

	Boolean deleteProductById(Integer productId);

	void getProductWithPagination(int pageNo, int pageSize, String sortBy, String sortDir);

}