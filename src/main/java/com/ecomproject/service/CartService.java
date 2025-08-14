package com.ecomproject.service;

import com.ecomproject.dto.CartDTO;
import com.ecomproject.dto.CartItemDTO;
import com.ecomproject.dto.ProductDTO;
import com.ecomproject.entity.Cart;
import com.ecomproject.entity.CartItem;
import com.ecomproject.entity.Product;
import com.ecomproject.entity.Users;
import com.ecomproject.mapper.ProductMapper;
import com.ecomproject.payload.ResponseData;
import com.ecomproject.payload.request.CartItemRequest;
import com.ecomproject.payload.request.CartRequest;
import com.ecomproject.repository.CartItemRepository;
import com.ecomproject.repository.CartRepository;
import com.ecomproject.repository.ProductRepository;
import com.ecomproject.repository.UsersRepository;
import com.ecomproject.service.imp.CartServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class CartService implements CartServiceImp {

    @Autowired
    CartRepository cartRepository;

    @Autowired
    UsersRepository usersRepository;

    @Autowired
    ProductRepository productRepository;

    @Autowired
    CartItemRepository cartItemRepository;


    @Override
    public ResponseData getAllCart(int userId) {
        ResponseData responseData = new ResponseData();
        Users user = usersRepository.findById(userId);
        if(user==null){
            responseData.setSuccess(false);
            responseData.setDescription("User not found");
            return responseData;
        }
        Cart cart=cartRepository.findByUser(user);
        if (cart == null) {
            cart = new Cart();
            cart.setStatus(1);
            cart.setUser(user);
            cart.setCreateDate(new Date());
            cart.setCartItems(new ArrayList<>());
            cartRepository.save(cart);
        }
        CartDTO cartDTO = new CartDTO();
        cartDTO.setCartId(cart.getId());
        cartDTO.setStatus(cart.getStatus());
        cartDTO.setCreateDate(cart.getCreateDate());
        int totalPrice=0;
        List<CartItemDTO> cartItemDTOS=new ArrayList<>();
        if (cart.getCartItems() != null) {
            for (CartItem cartItem : cart.getCartItems()) {
                CartItemDTO cartItemDTO = new CartItemDTO();
                cartItemDTO.setId(cartItem.getId());
                ProductDTO productDTO = ProductMapper.toProductDTO(cartItem.getProduct());
                cartItemDTO.setProduct(productDTO);
                cartItemDTO.setQuantity(cartItem.getQuantity());
                cartItemDTO.setPrice(cartItem.getPrice() * cartItem.getQuantity());
                cartItemDTO.setNote(cartItem.getNote());
                totalPrice += productDTO.getPrice() * cartItem.getQuantity();
                cartItemDTOS.add(cartItemDTO);
            }
        }
        cartDTO.setTotalPrice(totalPrice);
        cartDTO.setCartItems(cartItemDTOS);
        responseData.setSuccess(true);
        responseData.setData(cartDTO);
        return responseData;
    }

    @Override
    public ResponseData insertCart(CartRequest cartRequest) {
        ResponseData responseData = new ResponseData();
        Users user=usersRepository.findById(cartRequest.getUserId());
        if(user == null) {
            responseData.setSuccess(false);
            responseData.setDescription("User not found");
            return responseData;
        }
        Cart cart = cartRepository.findByUser(user);
        if(cart == null) {
            cart = new Cart();
            cart.setStatus(1);
            cart.setUser(user);
            cart.setCreateDate(new Date());
            cart.setCartItems(new ArrayList<>());
            cart.setTotalPrice(0);
            cartRepository.save(cart);
        }
        CartItem cartItem = new CartItem();
        CartItemRequest cartItemRequest = cartRequest.getCartItemRequest();
        Product product = productRepository.findById(cartItemRequest.getProductId());
        if(product == null) {
            responseData.setSuccess(false);
            responseData.setDescription("Product not found");
            return responseData;
        }
        cartItem.setCart(cart);
        cartItem.setProduct(product);
        cartItem.setQuantity(cartItemRequest.getQuantity());
        cartItem.setPrice(product.getPrice());
        cartItem.setCreateDate(new Date());
        cartItem.setNote(cartItemRequest.getNote());
        cart.setTotalPrice(cart.getTotalPrice() + product.getPrice());
        cart.getCartItems().add(cartItem);
        cartRepository.save(cart);
        responseData.setSuccess(true);
        responseData.setDescription("Success");
        return responseData;
    }

    @Override
    public ResponseData deleteCartItem(int cartItemId) {
        ResponseData responseData = new ResponseData();
        CartItem cartItem = cartItemRepository.findById(cartItemId);
        if(cartItem == null) {
            responseData.setSuccess(false);
            responseData.setDescription("Item not found");
            return responseData;
        }
        Cart cart = cartItem.getCart();
        cartItemRepository.delete(cartItem);
        int totalPrice = cart.getCartItems()
                .stream()
                .mapToInt(item -> item.getQuantity() * item.getProduct().getPrice())
                .sum();
        cart.setTotalPrice(totalPrice);
        cartRepository.save(cart);
        responseData.setSuccess(true);
        responseData.setDescription("Success");
        return responseData;
    }

    @Override
    public ResponseData updateQuantityCartItem(int cartItemId, int quantity) {
        ResponseData responseData = new ResponseData();
        CartItem cartItem = cartItemRepository.findById(cartItemId);
        if(cartItem == null) {
            responseData.setSuccess(false);
            responseData.setDescription("Item not found");
            return responseData;
        }
        Cart cart = cartItem.getCart();
        cartItem.setQuantity(quantity);
        int totalPrice = cart.getCartItems()
                .stream()
                .mapToInt(item -> item.getQuantity() * item.getProduct().getPrice())
                .sum();
        cart.setTotalPrice(totalPrice);
        cartRepository.save(cart);
        responseData.setSuccess(true);
        responseData.setDescription("Success");
        return responseData;
    }
}
