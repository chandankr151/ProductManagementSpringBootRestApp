package com.chandan.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.data.domain.Pageable;

import com.chandan.dto.ProductDto;
import com.chandan.model.Product;
import com.chandan.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepo productRepo;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public void getProductWithPagination(int pageNo, int pageSize, String sortBy, String sortDir) {

		Pageable pageable = PageRequest.of(pageNo, pageSize);
		Page<Product> allPages = productRepo.findAll(pageable);

		int totalPages = allPages.getTotalPages();
		long totalElements = allPages.getTotalElements();

		List<Product> content = allPages.getContent();
		boolean firstPage = allPages.isFirst();
		boolean lastPage = allPages.isLast();
		
		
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