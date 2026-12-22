package com.chandan.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.chandan.dto.ProductDto;
import com.chandan.dto.ProductResponse;
import com.chandan.model.Product;
import com.chandan.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepo productRepo;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public ProductResponse getProductWithPagination(int pageNo, int pageSize, String sortBy, String sortDir) {

//		Sort sort1 = Sort.by(sortBy).ascending();
//		Sort sort2 = Sort.by(sortBy).descending();
		
		Sort sort  = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending() ;
		
		Pageable pageable = PageRequest.of(pageNo, pageSize,sort);
		
		Page<Product> page = productRepo.findAll(pageable);

		List<Product> products = page.getContent();

		List<ProductDto> productDtos = products.stream().map(prod -> modelMapper.map(prod, ProductDto.class))
				.collect(Collectors.toList());

		long totalElements = page.getTotalElements();
		int totalPages = page.getTotalPages();
		boolean first = page.isFirst();
		boolean last = page.isLast();

		ProductResponse productResponse = ProductResponse.builder().products(productDtos).totalElements(totalElements)
				.totalPages(totalPages).isFirst(first).isLast(last).pageNo(pageNo).pageSize(pageSize).build();

		return productResponse;
	}

	@Override
	public Boolean saveProduct(ProductDto productDto) {

//		product.setName(productDto.getName());
//		product.setDescription(productDto.getDescription());
//		product.setPrice(productDto.getPrice());
//		product.setQuantity(productDto.getQuantity());

		Product product = modelMapper.map(productDto, Product.class);

		Product save = productRepo.save(product);
		if (ObjectUtils.isEmpty(save)) {
			return false;
		} else {
			return true;
		}
	}

	@Override
	public List<ProductDto> getAllProduct() {
		List<Product> productList = productRepo.findAll();

		List<ProductDto> productDtoList = productList.stream()
				.map(product -> modelMapper.map(product, ProductDto.class)).collect(Collectors.toList());
		return productDtoList;
	}

	@Override
	public ProductDto getProductById(Integer productId) {
		Product product = productRepo.findById(productId).get();
		ProductDto productDto = modelMapper.map(product, ProductDto.class);
		return productDto;
	}

	@Override
	public Boolean deleteProductById(Integer productId) {
		Product product = productRepo.findById(productId).get();
		if (!ObjectUtils.isEmpty(product)) {
			return true;
		} else {
			return false;
		}
	}

}