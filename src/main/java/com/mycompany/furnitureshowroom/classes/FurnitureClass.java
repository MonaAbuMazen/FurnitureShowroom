/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.classes;

/**
 *
 * @author Home
 */
public class FurnitureClass {
    
    private int furniture_id;
    private String furniture_category;
    private String furniture_section;
    
    public FurnitureClass(String furniture_category, String furniture_section){
        
        setFurnitureCategory(furniture_category);
        setFurnitureSection(furniture_section);
        
    }
    
    public FurnitureClass(int furniture_id, String furniture_category, String furniture_section){
        
        this.furniture_id = furniture_id;
        this.furniture_category = furniture_category;
        this.furniture_section = furniture_section;
        
    }
    
    public void setFurnitureId(int furniture_id){
        
        this.furniture_id = furniture_id;
        
    }
    
    public int getFurnitureId(){
        
        return furniture_id;
        
    }
    
    public void setFurnitureCategory(String furniture_category){
        
        if(furniture_category == null || furniture_category.isEmpty())
            throw new IllegalArgumentException("Category is required");
                
        if(!furniture_category.matches("[\\p{L} .'-]+"))
            throw new IllegalArgumentException("Category must not contain digits or symbols");
        
        Validator.checkLength(furniture_category, 15, "Category");
        
        this.furniture_category = furniture_category;
        
    }
    
    public String getFurnitureCategory(){
        
        return furniture_category;
        
    }
    
    public void setFurnitureSection(String furniture_section){
        
        if(furniture_section == null || furniture_section.isEmpty())
            throw new IllegalArgumentException("Section is required");
        
        Validator.checkLength(furniture_section, 15, "Section");
        
        if(!furniture_section.matches("[\\p{L} .'-]+"))
            throw new IllegalArgumentException("Section must not contain digits or symbols");
        
        this.furniture_section = furniture_section;
        
    }
    
    public String getFurnitureSection(){
        
        return furniture_section;
        
    }
    
    @Override
    public String toString(){
        
        return furniture_id + " - " + furniture_category + " (" + furniture_section + ")";
        
    }
    
}
