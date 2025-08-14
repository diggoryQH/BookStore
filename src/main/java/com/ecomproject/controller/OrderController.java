package com.ecomproject.controller;

import com.ecomproject.dto.OrderDTO;
import com.ecomproject.payload.ResponseData;
import com.ecomproject.payload.request.OrderInCartRequest;
import com.ecomproject.payload.request.OrderRequest;
import com.ecomproject.service.imp.OrderServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    OrderServiceImp orderServiceImp;

    @GetMapping("/admin/getall")
    public ResponseEntity<?> getAll(){
        ResponseData responseData = orderServiceImp.getAll();
        return new ResponseEntity<>(responseData, HttpStatus.OK);
    }

    @GetMapping("/get/{userId}")
    public ResponseEntity<?> getOrder(@PathVariable int userId) {
        ResponseData responseData = orderServiceImp.getAllOrders(userId);
        return new ResponseEntity<>(responseData, HttpStatus.OK);
    }

    @GetMapping("details/{orderId}")
    public ResponseEntity<?> getOrderById(@PathVariable int orderId) {
        ResponseData responseData = new ResponseData();
        OrderDTO orderDTO = orderServiceImp.getOrderById(orderId);
        responseData.setData(orderDTO);
        return new ResponseEntity<>(responseData, HttpStatus.OK);
    }

    @PostMapping("/insert")
    public ResponseEntity<?> insert(@RequestBody OrderRequest orderRequest) {
        ResponseData responseData = orderServiceImp.insertOrder(orderRequest);
        return new ResponseEntity<>(responseData, HttpStatus.OK);
    }

    @PostMapping("/insert/checkout")
    public ResponseEntity<?> insertCheckout(@RequestBody OrderInCartRequest orderInCartRequest) {
        ResponseData responseData = orderServiceImp.checkOutInCart(orderInCartRequest);
        return new ResponseEntity<>(responseData, HttpStatus.OK);
    }

    @PutMapping("/admin/solve/{orderId}")
    public ResponseEntity<?> solveOrder(@PathVariable int orderId,@RequestParam int status) {
        ResponseData responseData = new ResponseData();
        boolean isSuccess = orderServiceImp.changStatusOrder(orderId,status);
        responseData.setData(isSuccess);
        return new ResponseEntity<>(responseData, HttpStatus.OK);
    }
}
