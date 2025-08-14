package com.ecomproject.service;

import com.ecomproject.dto.CategoryDTO;
import com.ecomproject.dto.ProductDTO;
import com.ecomproject.entity.Category;
import com.ecomproject.entity.Product;
import com.ecomproject.mapper.ProductMapper;
import com.ecomproject.repository.CategoryRepository;
import com.ecomproject.repository.ProductRepository;
import com.ecomproject.service.imp.CategoryServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class CategoryService implements CategoryServiceImp {

    @Autowired
    CategoryRepository categoryRepository;
    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<CategoryDTO> getAllCategories() {
        List<Category> listCategory = categoryRepository.findAll();
        List<CategoryDTO> listCate=new ArrayList<>();
        for(Category category : listCategory){
            CategoryDTO categoryDTO=new CategoryDTO();
            categoryDTO.setId(category.getId());
            categoryDTO.setName(category.getNameCate());
            List<ProductDTO> productDTOList= ProductMapper.toProductDTOList(category.getListProduct());
            categoryDTO.setProducts(productDTOList);
            listCate.add(categoryDTO);
        }
        return listCate;
    }

    @Override
    public CategoryDTO getCategoryById(int id,int page) {
        Category category=categoryRepository.findById(id);
        CategoryDTO categoryDTO=new CategoryDTO();
        categoryDTO.setId(category.getId());
        categoryDTO.setName(category.getNameCate());
        Pageable pageable = PageRequest.of(page,12);
        Page<Product> productPage = productRepository.findByCategoryId(id,pageable);
        List<ProductDTO> productDTOList= ProductMapper.toProductDTOList(productPage.getContent());
        categoryDTO.setProducts(productDTOList);
        categoryDTO.setTotalPages(productPage.getTotalPages());
        categoryDTO.setTotalItems(productPage.getTotalElements());
        return categoryDTO;
    }
}
