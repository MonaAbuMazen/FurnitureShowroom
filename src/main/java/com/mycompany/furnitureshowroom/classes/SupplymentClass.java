/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.classes;

/**
 *
 * @author Home
 */

import java.math.BigDecimal;
import java.time.LocalDate;


public class SupplymentClass {
    
    private int supplyment_id;
    private int supplier_id;
    private int furniture_id;
    private int warehouse_id;
    private LocalDate request_date;
    private LocalDate supply_date;
    private String supplied_color;
    private String supplied_size;
    private int supplied_quantity;
    private BigDecimal furniture_purchase_price;
    
    public SupplymentClass(){
        
    }

    public SupplymentClass(int supplyment_id, int supplier_id, int furniture_id, int warehouse_id, LocalDate request_date, LocalDate supply_date
                   , String supplied_color, String supplied_size, int supplied_quantity, BigDecimal furniture_purchase_price){

        this.supplyment_id = supplyment_id;
        this.supplier_id = supplier_id;
        this.furniture_id = furniture_id;
        this.warehouse_id = warehouse_id;
        this.request_date = request_date;
        this.supply_date = supply_date;
        this.supplied_color = supplied_color;
        this.supplied_size = supplied_size;
        this.supplied_quantity = supplied_quantity;
        this.furniture_purchase_price = furniture_purchase_price;
        
    }

    public SupplymentClass(int supplier_id, int furniture_id, int warehouse_id, LocalDate request_date, LocalDate supply_date
                       , String supplied_color, String supplied_size, int supplied_quantity, BigDecimal furniture_purchase_price){

        setSupplierId(supplier_id);
        setFurnitureId(furniture_id);
        setWarehouseId(warehouse_id);
        setRequestDate(request_date);
        setSupplyDate(supply_date);
        setSuppliedColor(supplied_color);
        setSuppliedSize(supplied_size);
        setSuppliedQuantity(supplied_quantity);
        setFurniturePurchasePrice(furniture_purchase_price);
        
    }
    
    //public SupplymentClass
    
    public void setSupplymentId(int supplyment_id){
        
        if(supplyment_id <= 0)
                throw new IllegalArgumentException("Supplyment ID must not be negative or zero");
        
        this.supplyment_id = supplyment_id;
        
    }
    
    public int getSupplymentId(){
        
        return supplyment_id;
        
    }
    
    public void setSupplierId(int supplier_id){
        
        if(supplier_id == 0)
            throw new IllegalArgumentException("Supplier ID is required");
        
        if(supplier_id < 0)
                throw new IllegalArgumentException("Supplier ID is required and must not be negative or zero");
        
        this.supplier_id = supplier_id;
        
    }
    
    public int getSupplierId(){
        
        return supplier_id;
        
    }
    
    public void setFurnitureId(int furniture_id){
        
        if(furniture_id == 0)
            throw new IllegalArgumentException("Furniture ID is required");
        
        if(furniture_id < 0)
                throw new IllegalArgumentException("Furniture ID must not be negative or zero");
        
        this.furniture_id = furniture_id;
        
    }
    
    public  int getFurnitureId(){
        
        return furniture_id;
        
    }
    
    public void setWarehouseId(int warehouse_id){
        
        if(warehouse_id == 0)
            throw new IllegalArgumentException("Warehouse is required");
        
        if(warehouse_id < 0)
            throw new IllegalArgumentException("Warehouse ID must not be negative");
        
        this.warehouse_id = warehouse_id;
    
    }

    public int getWarehouseId(){
        
        return warehouse_id;
    
    }
    
    public void setRequestDate(LocalDate request_date){
       
        if(request_date != null)
            if(request_date.isAfter(LocalDate.now()))
                throw new IllegalArgumentException("Request Date cannot be in the future");           
        
        this.request_date = request_date;

    }

    public LocalDate getRequestDate(){

        return request_date;

    }

    public void setSupplyDate(LocalDate supply_date){
    
        if(supply_date != null && request_date != null && supply_date.isBefore(request_date))
        throw new IllegalArgumentException("Supply Date cannot be before request date");
    
        this.supply_date = supply_date;

    }

    public LocalDate getSupplyDate(){

        return supply_date;

    }
    
    public void setSuppliedColor(String supplied_color){

        if(supplied_color == null || supplied_color.isEmpty())   
            throw new IllegalArgumentException("Supplied Color is required");   

        if(!supplied_color.matches("[\\p{L} ]+"))
            throw new IllegalArgumentException("Supplier color cannot contain digits or symbols");

        Validator.checkLength(supplied_color, 30, "Color");

        this.supplied_color = supplied_color;

    }

    public String getSuppliedColor(){

        return supplied_color;

    }

    public void setSuppliedSize(String supplied_size){
    
        if(supplied_size == null || supplied_size.isEmpty())
            throw new IllegalArgumentException("Supplier Size is required");
        
        if(!supplied_size.matches("[\\p{L}\\d x.×-]+"))
            throw new IllegalArgumentException("Supplier Size cannot contain symbols");

        Validator.checkLength(supplied_size, 30, "Size");

        this.supplied_size = supplied_size;

    }

    public String getSuppliedSize(){

        return supplied_size;

    }

    public void setSuppliedQuantity(int supplied_quantity){

        if(supplied_quantity == 0)   
            throw new IllegalArgumentException("Supplied Quantity is required"); 
        
        if(supplied_quantity < 0)
            throw new IllegalArgumentException("Supplier Quantity  must be greater than zero");

        this.supplied_quantity = supplied_quantity;

    }

    public int getSuppliedQuantity(){

        return supplied_quantity;

    }

    public void setFurniturePurchasePrice(BigDecimal furniture_purchase_price){

        if (furniture_purchase_price == null || furniture_purchase_price.signum() == 0)
            throw new IllegalArgumentException("Furniture Purchase Price is required");
        if (furniture_purchase_price.signum() < 0)
            throw new IllegalArgumentException("Furniture Purchase Price must be greater than zero");
        
        this.furniture_purchase_price = furniture_purchase_price;

    }

    public BigDecimal getFurniturePurchasePrice(){

        return furniture_purchase_price;

    }
    
}
