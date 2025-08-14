package com.ecomproject.service.imp;

import com.ecomproject.payload.ResponseData;

public interface MailServiceImp {
    ResponseData sentForgotPasswordMail(String fullname, String toAddress, String verifyCode);
    ResponseData validateCode(String email, String resetCode);
}
