package com.ecomproject.controller;

import com.ecomproject.payload.ResponseData;
import com.ecomproject.payload.request.SignUpRequest;
import com.ecomproject.service.imp.UserServiceImp;
import com.ecomproject.utils.JwtUtilHelper;
import com.ecomproject.service.imp.LoginServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/login")
public class LoginController {

    @Autowired
    LoginServiceImp loginServiceImp;

    @Autowired
    JwtUtilHelper jwtUtilHelper;

    @Autowired
    UserServiceImp userServiceImp;

    @PostMapping("/signin")
    public ResponseEntity<?> signin(@RequestParam String userName, @RequestParam String password) {
        return new ResponseEntity<>(loginServiceImp.checkLogin(userName, password), HttpStatus.OK);
    }

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignUpRequest signUpRequest) {
        ResponseData responseData = loginServiceImp.addUser(signUpRequest);
        return new ResponseEntity<>(responseData, HttpStatus.OK);
    }
}
