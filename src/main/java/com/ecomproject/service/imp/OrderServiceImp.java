package com.ecomproject.service.imp;

import com.ecomproject.dto.OrderDTO;
import com.ecomproject.payload.ResponseData;
import com.ecomproject.payload.request.OrderInCartRequest;
import com.ecomproject.payload.request.OrderRequest;

public interface OrderServiceImp {
    ResponseData getAll();
    ResponseData getAllOrders(int userId);
    OrderDTO getOrderById(int orderId);
    ResponseData insertOrder(OrderRequest orderRequest);
    ResponseData checkOutInCart(OrderInCartRequest orderInCartRequest);
    boolean changStatusOrder(int orderId,int status);
}
