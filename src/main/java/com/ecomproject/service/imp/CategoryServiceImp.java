package com.ecomproject.service.imp;


import com.ecomproject.dto.CategoryDTO;

import java.util.List;

public interface CategoryServiceImp {
    List<CategoryDTO> getAllCategories();
    CategoryDTO getCategoryById(int id,int page);
}
