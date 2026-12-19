/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.furnitureshowroom.classes;

public class DeliveryStaffClass extends EmployeeClass{

    private String deliveryStaffRole;
    private int employeeId;
    private String deliveryVanLicense;

    public DeliveryStaffClass() {
    }

    public DeliveryStaffClass(EmployeeClass base, String deliveryStaffRole, String deliveryVanLicense) {

        this.deliveryStaffRole = deliveryStaffRole;
        this.employeeId = employeeId;
        this.deliveryVanLicense = deliveryVanLicense;
    }

    public String getDeliveryStaffRole() {
        return deliveryStaffRole;
    }

    public void setDeliveryStaffRole(String deliveryStaffRole) {
        this.deliveryStaffRole = deliveryStaffRole;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getDeliveryVanLicense() {
        return deliveryVanLicense;
    }

    public void setDeliveryVanLicense(String deliveryVanLicense) {
        this.deliveryVanLicense = deliveryVanLicense;
    }
}
