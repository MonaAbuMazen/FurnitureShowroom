/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.classes;

/**
 *
 * @author Home
 */
public class AccountantClass extends EmployeeClass {
 
    private String accountant_role;

    public AccountantClass(EmployeeClass e, String role){
        
        super(e);
        setAccountantRole(role);

        if(getUsername() == null)
            throw new IllegalArgumentException("Username is required for an accountant");
        
        if(getPassword() == null)
            throw new IllegalArgumentException("Password is required for an accountant");
    
    }

    public void setAccountantRole(String role){
        
        if(role == null || role.isEmpty())
            throw new IllegalArgumentException("Accountant Role is required");
        
        if(!role.matches("[\\p{L} ]+"))
            throw new IllegalArgumentException("Accountant Role must contain letters only");
        
        this.accountant_role = role;
    
    }
    
    public String getAccountantRole(){ 
        
        return accountant_role;
    
    }
    
}
