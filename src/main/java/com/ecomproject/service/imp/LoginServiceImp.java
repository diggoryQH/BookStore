package com.ecomproject.service.imp;

import com.ecomproject.dto.UsersDTO;
import com.ecomproject.payload.ResponseData;
import com.ecomproject.payload.request.SignUpRequest;

import java.util.List;

public interface LoginServiceImp {
    List<UsersDTO> getAllUser();
    ResponseData checkLogin(String usernameOrEmail, String password);
    Boolean isPhoneExists(String phone);
    Boolean isEmailExists(String email);
    ResponseData addUser(SignUpRequest signUpRequest);
}
