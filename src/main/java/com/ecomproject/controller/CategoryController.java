package com.ecomproject.controller;

import com.ecomproject.service.imp.CategoryServiceImp;
import com.ecomproject.service.imp.ProductServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/category")
public class CategoryController {
    @Autowired
    CategoryServiceImp categoryServiceImp;

    @Autowired
    ProductServiceImp productServiceImp;


    @GetMapping("")
    public ResponseEntity<?> getAllCategories() {

        return new ResponseEntity<>(categoryServiceImp.getAllCategories(), HttpStatus.OK);
    }

    @GetMapping("/productincate")
    public ResponseEntity<?> getCategoryById(@RequestParam int id, @RequestParam(defaultValue = "0") int page) {

        return new ResponseEntity<>(categoryServiceImp.getCategoryById(id,page),HttpStatus.OK);
    }

}
