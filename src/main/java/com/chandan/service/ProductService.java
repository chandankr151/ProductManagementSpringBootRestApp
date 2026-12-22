package com.chandan.service;

import java.util.List;

import com.chandan.dto.ProductDto;
import com.chandan.dto.ProductResponse;

public interface ProductService {

	Boolean saveProduct(ProductDto productDto);

	List<ProductDto> getAllProduct();

	ProductDto getProductById(Integer productId);

	Boolean deleteProductById(Integer productId);

	ProductResponse getProductWithPagination(int pageNo, int pageSize, String sortBy, String sortDir);

}