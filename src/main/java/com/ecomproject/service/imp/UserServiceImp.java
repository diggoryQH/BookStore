package com.ecomproject.service.imp;

import com.ecomproject.dto.UsersDTO;
import com.ecomproject.payload.ResponseData;
import com.ecomproject.payload.request.ChangeInfoRequest;
import com.ecomproject.payload.request.ChangePasswordRequest;
import com.ecomproject.payload.request.EditUserRequest;

import java.util.List;

public interface UserServiceImp {
    List<UsersDTO> getAllUsers();
    UsersDTO findUserById(int id);
    UsersDTO findUserByUsername(String username);
    boolean changeInfo(ChangeInfoRequest changeInfoRequest);
    ResponseData changePassword(ChangePasswordRequest changePasswordRequest);
    ResponseData resetPassword(String email, String code, String newPassword);
    boolean editUser(EditUserRequest editUserRequest);
    boolean lockUser(int id);
    boolean unlockUser(int id);
    boolean deleteUser(int id);
}
