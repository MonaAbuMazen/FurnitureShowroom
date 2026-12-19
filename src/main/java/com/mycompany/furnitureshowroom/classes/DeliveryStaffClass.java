/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.classes;

/**
 *
 * @author Home
 */
public class DeliveryStaffClass extends EmployeeClass{
    
    private String delivery_staff_role;
    private String delivery_van_license;

    public DeliveryStaffClass(EmployeeClass e, String role, String van_license){
        
        super(e);
        setDeliveryStaffRole(role);
        setDeliveryVanLicense(van_license);
    
    }

    public void setDeliveryStaffRole(String role){
        
        if(role == null || role.isEmpty())
            throw new IllegalArgumentException("Delivery Role is required");
        
        if(!role.matches("[\\p{L} ]+"))
            throw new IllegalArgumentException("Delivery Role must contain letters only");
        
        this.delivery_staff_role = role;
    
    }
    
    public String getDeliveryStaffRole(){
        
        return delivery_staff_role; 
    
    }

    public void setDeliveryVanLicense(String van_license){
        
        if(van_license == null || van_license.isEmpty())
            throw new IllegalArgumentException("Van License is required");
        
        if(!van_license.matches("[\\p{L}\\d -]+"))
            throw new IllegalArgumentException("Van License must not contain symbols");
        
        this.delivery_van_license = van_license;
    
    }
    
    public String getDeliveryVanLicense(){ 
        
        return delivery_van_license;
    
    }
    
}
