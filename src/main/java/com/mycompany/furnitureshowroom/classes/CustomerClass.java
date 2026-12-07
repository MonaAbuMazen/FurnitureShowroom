/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.furnitureshowroom.classes;

public class CustomerClass {

    private int customerId;
    private String customerFirstName;
    private String customerMiddleName;
    private String customerLastName;
    private String customerPrimaryPhone;
    private String customerSecondaryPhone;

    // Default Constructor
    public CustomerClass() {

    }

    // Getters and Setters

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerFirstName(String customerFirstName) {
        this.customerFirstName = customerFirstName;
    }

    public String getCustomerFirstName() {
        return customerFirstName;
    }

    public void setCustomerMiddleName(String customerMiddleName) {
        this.customerMiddleName = customerMiddleName;
    }

    public String getCustomerMiddleName() {
        return customerMiddleName;
    }

    public void setCustomerLastName(String customerLastName) {
        this.customerLastName = customerLastName;
    }

    public String getCustomerLastName() {
        return customerLastName;
    }

    public void setCustomerPrimaryPhone(String customerPrimaryPhone) {
        this.customerPrimaryPhone = customerPrimaryPhone;
    }

    public String getCustomerPrimaryPhone() {
        return customerPrimaryPhone;
    }

    public void setCustomerSecondaryPhone(String customerSecondaryPhone) {
        this.customerSecondaryPhone = customerSecondaryPhone;
    }

    public String getCustomerSecondaryPhone() {
        return customerSecondaryPhone;
    }
}
