package com.satag.ecommerce.service;


import com.satag.ecommerce.dto.Purchase;
import com.satag.ecommerce.dto.PurchaseResponse;

public interface CheckoutService {

    PurchaseResponse placeOrder(Purchase purchase);
}