/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.classes;

/**
 *
 * @author Home
 */
public class WarehouseKeeperClass extends EmployeeClass {
    
    private int warehouse_keeper_number;

    public WarehouseKeeperClass(EmployeeClass e){
        
        super(e);
    
    }

    public WarehouseKeeperClass(EmployeeClass e, int warehouse_keeper_number){
        
        super(e);
        this.warehouse_keeper_number = warehouse_keeper_number;
    
    }

    public int getWarehouseKeeperNumber(){
        
        return warehouse_keeper_number; 
    
    }
    
}
