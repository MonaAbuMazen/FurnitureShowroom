/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.classes;

/**
 *
 * @author Home
 */


public class SupplierClass {

    private int supplier_id;
    private String supplier_name;
    private String supplier_phone;
    private String supplier_email_address;
    private String supplier_city;
    private String supplier_street;
    private String supplier_tax_number;
    
    public SupplierClass(){
        
    }

    public SupplierClass(int supplier_id, String supplier_name, String supplier_phone, String supplier_email_address
                       , String supplier_city, String supplier_street, String supplier_tax_number){
        
        this.supplier_id = supplier_id;
        this.supplier_name = supplier_name;
        this.supplier_phone = supplier_phone;
        this.supplier_email_address = supplier_email_address;
        this.supplier_city = supplier_city;
        this.supplier_street = supplier_street;
        this.supplier_tax_number = supplier_tax_number;
        
    }
    
    public SupplierClass(String supplier_name, String supplier_phone, String supplier_email_address
                       , String supplier_city, String supplier_street, String supplier_tax_number){
        
        this.supplier_name = supplier_name;
        this.supplier_phone = supplier_phone;
        this.supplier_email_address = supplier_email_address;
        this.supplier_city = supplier_city;
        this.supplier_street = supplier_street;
        this.supplier_tax_number = supplier_tax_number;
        
    }
    
    public void setSupplierId(int supplier_id){

    this.supplier_id = supplier_id;

    }

    public int getSupplierId(){

        return supplier_id;

    }

    public void setSupplierName(String supplier_name){

    if(supplier_name.isEmpty() || supplier_name == null)   
        throw new IllegalArgumentException("Supplier Name is required");
        
    if(!supplier_name.matches("[\\p{L}\\d _.'&-]+"))
        throw new IllegalArgumentException("Supplier Name must not contain digits or symbals");
    
    this.supplier_name = supplier_name;

    }

    public String getSupplierName(){

        return supplier_name;

    }
    
    public void setSupplierPhone(String supplier_phone){

    if(supplier_phone.isEmpty() || supplier_phone == null)   
        throw new IllegalArgumentException("Supplier Phone is required");   
        
    if(!supplier_phone.matches("\\d{9,10}"))
        throw new IllegalArgumentException("Supplier Phone must be 9-10 digits");
       
    this.supplier_phone = supplier_phone;

    }

    public String getSupplierPhone(){

        return supplier_phone;

    }

    public void setSupplierEmailAddress(String supplier_email_address){
    
    //supplier email address is optional --> null or empty or filled with match
    if(!supplier_email_address.isEmpty() && !supplier_email_address.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$"))
        throw new IllegalArgumentException("Invalid Email Address");
    
    this.supplier_email_address = supplier_email_address;

    }

    public String getSupplierEmailAddress(){

        return supplier_email_address;

    }

    public void setSupplierCity(String supplier_city){

    if(supplier_city.isEmpty() || supplier_city == null)
        throw new IllegalArgumentException("Supplier City is required");
    
    if(!supplier_city.matches("[\\p{L} .'-]+"))
        throw new IllegalArgumentException("Supplier City must not contain digits or symbals");

    this.supplier_city = supplier_city;

    }

    public String getSupplierCity(){

        return supplier_city;

    }

    public void setSupplierStreet(String supplier_street){

    if(supplier_street.isEmpty() || supplier_street == null)
        throw new IllegalArgumentException("Supplier street is required");
    
    if(!supplier_street.matches("[\\p{L}\\d _.,'/-]+"))
        throw new IllegalArgumentException("Supplier street must not contain digits or symbals");
        
    this.supplier_street = supplier_street;

    }

    public String getSupplierStreet(){

        return supplier_street;

    }

    public void setSupplierTaxNumber(String supplier_tax_number){

    if(supplier_tax_number.isEmpty() || supplier_tax_number == null)   
        throw new IllegalArgumentException("Supplier Tax Number is required");   
        
    if(!supplier_tax_number.matches("\\d{9,10}"))
        throw new IllegalArgumentException("Supplier Tax Number must be 9-10 digits");
        
    this.supplier_tax_number = supplier_tax_number;

    }

    public String getSupplierTaxNumber(){

        return supplier_tax_number;

    }
    
}
