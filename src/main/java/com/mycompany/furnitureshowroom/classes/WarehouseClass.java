/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.classes;

/**
 *
 * @author Home
 */

public class WarehouseClass {
    
    private int warehouse_id;
    private String warehouse_city;
    private String warehouse_street;
    private int warehouse_building_No;
    private String warehouse_phone;
    
   public WarehouseClass(){
       
   }
    
   public WarehouseClass(int warehouse_id, String warehouse_city, String warehouse_street
           , int warehouse_building_No, String warehouse_phone){
        
        this.warehouse_id = warehouse_id;
        this.warehouse_city = warehouse_city;
        this.warehouse_street = warehouse_street;
        this.warehouse_building_No = warehouse_building_No;
        this.warehouse_phone = warehouse_phone;
        
    }
   
   public WarehouseClass(String warehouse_city, String warehouse_street, int warehouse_building_No, String warehouse_phone){
       
       setWarehouseCity(warehouse_city);
       setWarehouseStreet(warehouse_street);
       setWarehouseBuildingNo(warehouse_building_No);
       setWarehousePhone(warehouse_phone);
       
   }
   
   public void setWarehouseId(int warehouse_id){
       
       if(warehouse_id <= 0)
                throw new IllegalArgumentException("Warehouse ID must not be negative or zero");
    
       this.warehouse_id = warehouse_id;
       
   }
   
   public int getWarehouseId(){
       
       return warehouse_id;
       
   }
   
   public void setWarehouseCity(String warehouse_city){
       
       if(warehouse_city == null || warehouse_city.isEmpty())   
            throw new IllegalArgumentException("City is required");

        if(!warehouse_city.matches("[\\p{L}\\d _.'&-]+"))
            throw new IllegalArgumentException("City must not contain digits or symbols");

        Validator.checkLength(warehouse_city, 30, "Warehouse city");

       this.warehouse_city = warehouse_city;
       
   }
   
   public String getWarehouseCity(){
       
       return warehouse_city;
       
   }
   
   public void setWarehouseStreet(String warehouse_street){
       
       if(warehouse_street == null || warehouse_street.isEmpty())   
            throw new IllegalArgumentException("Street is required");

        if(!warehouse_street.matches("[\\p{L}\\d _.'&-]+"))
            throw new IllegalArgumentException("Street must not contain digits or symbols");

        Validator.checkLength(warehouse_street, 30, "Warehouse street");

       this.warehouse_street = warehouse_street;
       
   }
   
   public String getWarehouseStreet(){
       
       return warehouse_street;
       
   }
   
   public void setWarehouseBuildingNo(int warehouse_building_No){
       
       if(warehouse_building_No == 0)   
            throw new IllegalArgumentException("Warehouse Building Number is required");   
       
       if(warehouse_building_No < 0)
                       throw new IllegalArgumentException("Warehouse Building Number must be greater than zero");   

       this.warehouse_building_No = warehouse_building_No;
       
   }
   
   public int getWarehouseBuildingNo(){
       
       return warehouse_building_No;
       
   }
   
   public void setWarehousePhone(String warehouse_phone){
       
       if(warehouse_phone == null || warehouse_phone.isEmpty())   
            throw new IllegalArgumentException("Warehouse Phone is required");   

        if(!warehouse_phone.matches("\\d{9,10}"))
            throw new IllegalArgumentException("Warehouse Phone must be 9-10 digits");

       this.warehouse_phone = warehouse_phone;
       
   }
   
   public String getWarehousePhone(){
       
       return warehouse_phone;
       
   }
   
   @Override
   public String toString(){
        
       return warehouse_id + " - " + warehouse_city + " (" + warehouse_street + ")";
   
   }
    
}
