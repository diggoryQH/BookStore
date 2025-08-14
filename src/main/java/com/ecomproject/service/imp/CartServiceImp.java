package com.ecomproject.service.imp;

import com.ecomproject.payload.ResponseData;
import com.ecomproject.payload.request.CartRequest;


public interface CartServiceImp {
    ResponseData getAllCart(int userId);
    ResponseData insertCart(CartRequest cartRequest);
    ResponseData deleteCartItem(int cartItemId);
    ResponseData updateQuantityCartItem(int cartItemId,int quantity);
}
