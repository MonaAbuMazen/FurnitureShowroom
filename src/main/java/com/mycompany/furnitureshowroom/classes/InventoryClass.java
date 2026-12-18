/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.classes;

import java.math.BigDecimal;

/**
 *
 * @author Home
 */
public class InventoryClass {
    
    private int inventory_id;
    private int furniture_id;
    private String furniture_category;
    private String furniture_section;
    private int warehouse_id;
    private String inventory_color;
    private String inventory_size;
    private BigDecimal inventory_selling_price;
    private int inventory_current_quantity;   
    
    public InventoryClass(int inventory_id, int furniture_id, String furniture_category, String furniture_section
                         , int warehouse_id, String inventory_color, String inventory_size, BigDecimal inventory_selling_price
                         , int inventory_current_quantity){
        
        this.inventory_id = inventory_id;
        this.furniture_id = furniture_id;
        this.furniture_category = furniture_category;
        this.furniture_section = furniture_section;
        this.warehouse_id = warehouse_id;
        this.inventory_color = inventory_color;
        this.inventory_size = inventory_size;
        this.inventory_selling_price = inventory_selling_price;
        this.inventory_current_quantity = inventory_current_quantity;
        
    }
    
    public int getInventoryId(){ 
        
        return inventory_id; 
    
    }
    
    public int getFurnitureId(){ 
        
        return furniture_id; 
    
    }
    
    public String getFurnitureCategory(){ 
        
        return furniture_category; 
    
    }

    public String getFurnitureSection(){ 
        
        return furniture_section; 
    
    }
    
    public int getWarehouseId(){ 
        
        return warehouse_id; 
    
    }
    
    public String getInventoryColor(){ 
        
        return inventory_color; 
    
    }
    
    public String getInventorySize(){ 
        
        return inventory_size; 
    
    }
    
    public BigDecimal getInventorySellingPrice(){ 
        
        return inventory_selling_price; 
    
    }
    
    public int getInventoryCurrentQuantity(){ 
        
        return inventory_current_quantity; 
    
    }
    
}
