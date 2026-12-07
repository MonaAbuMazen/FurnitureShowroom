
package com.mycompany.furnitureshowroom.classes;

import java.time.LocalDate;  
import java.math.BigDecimal;

public class OrderClass {

    private int orderId;
    private int customerId;
    private LocalDate orderDate;
    private String orderPaymentType;
    private String orderReceivingType;
    private Integer orderReceiptNumber;   //INTEGER -> because it can be null.
    private BigDecimal discountRate;

    // Empty Constructor
    public OrderClass() {
    }

    // Parameterized Constructor
    public OrderClass(int orderId, int customerId,
            LocalDate orderDate, String orderPaymentType,
            String orderReceivingType, int orderReceiptNumber,
            BigDecimal discountRate) {

        this.orderId = orderId;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.orderPaymentType = orderPaymentType;
        this.orderReceivingType = orderReceivingType;
        this.orderReceiptNumber = orderReceiptNumber;
        this.discountRate = discountRate;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public String getOrderPaymentType() {
        return orderPaymentType;
    }

    public void setOrderPaymentType(String orderPaymentType) {
        this.orderPaymentType = orderPaymentType;
    }

    public String getOrderReceivingType() {
        return orderReceivingType;
    }

    public void setOrderReceivingType(String orderReceivingType) {
        this.orderReceivingType = orderReceivingType;
    }

    public Integer getOrderReceiptNumber() {
        return orderReceiptNumber;
    }

    public void setOrderReceiptNumber(Integer orderReceiptNumber) {
        this.orderReceiptNumber = orderReceiptNumber;
    }

    public BigDecimal getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(BigDecimal discountRate) {
        this.discountRate = discountRate;
    }
}
