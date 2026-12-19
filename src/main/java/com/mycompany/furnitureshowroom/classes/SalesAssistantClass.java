/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.classes;

/**
 *
 * @author Home
 */
public class SalesAssistantClass extends EmployeeClass {
    
    private String sales_assistant_section;

    public SalesAssistantClass(EmployeeClass e, String section){
        
        super(e);
        setSalesAssistantSection(section);
    
    }

    public void setSalesAssistantSection(String section){
        
        if(section == null || section.isEmpty())
            throw new IllegalArgumentException("Sales Assistant Section is required");
        
        if(!section.matches("[\\p{L} ]+"))
            throw new IllegalArgumentException("Section must contain letters only");
        
        this.sales_assistant_section = section;
    
    }
    
    public String getSalesAssistantSection(){ 
        
        return sales_assistant_section; 
    
    }
    
}
