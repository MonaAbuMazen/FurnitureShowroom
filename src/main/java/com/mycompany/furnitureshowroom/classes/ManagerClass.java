/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.classes;

/**
 *
 * @author Home
 */
public class ManagerClass extends EmployeeClass {
    
    private int manager_number;
    private int manager_office_number;

    public ManagerClass(EmployeeClass e, int office_number){
        
        super(e);
        setManagerOfficeNumber(office_number);

        if(getUsername() == null)
            throw new IllegalArgumentException("Username is required for a manager");
        
        if(getPassword() == null)
            throw new IllegalArgumentException("Password is required for a manager");
    
    }

    public void setManagerOfficeNumber(int office_number){
       
        if(office_number == 0)
            throw new IllegalArgumentException("Office Number is required");
        
        if(office_number < 0)
            throw new IllegalArgumentException("Office Number must be greater than zero");
        
        this.manager_office_number = office_number;
    
    }
    
    public int getManagerOfficeNumber(){ 
        
        return manager_office_number; 
    
    }

    public int getManagerNumber(){ 
        
        return manager_number; 
    
    }
    
}
