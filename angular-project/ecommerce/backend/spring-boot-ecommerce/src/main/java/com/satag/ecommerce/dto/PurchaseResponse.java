package com.satag.ecommerce.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

//@Data //COMMENTED 11nov

@Getter
@Setter
public class PurchaseResponse {

    private final String orderTrackingNumber;

//added
    public PurchaseResponse(String orderTrackingNumber) {

        this.orderTrackingNumber = orderTrackingNumber;
    }


}