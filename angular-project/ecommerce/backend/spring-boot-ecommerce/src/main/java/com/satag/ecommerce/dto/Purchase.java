package com.satag.ecommerce.dto;

import com.satag.ecommerce.entity.Address;
import com.satag.ecommerce.entity.Customer;
import com.satag.ecommerce.entity.Order;
import com.satag.ecommerce.entity.OrderItem;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

//@Data

@Getter
@Setter
public class Purchase {


    private Customer customer;
    private Address shippingAddress;
    private Address billingAddress;
    private Order order;
    private Set<OrderItem> orderItems;


    //added
    public Purchase(Customer customer, Address shippingAddress, Address billingAddress, Order order, Set<OrderItem> orderItems) {
        this.customer = customer;
        this.shippingAddress = shippingAddress;
        this.billingAddress = billingAddress;
        this.order = order;
        this.orderItems = orderItems;
    }


    // added
    public Order getOrder() {
        return this.order;
    }
    public Set<OrderItem> getOrderItems() {
        return orderItems;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Address getShippingAddress() {
        return shippingAddress;
    }

    public Address getBillingAddress() {
        return billingAddress;
    }


}