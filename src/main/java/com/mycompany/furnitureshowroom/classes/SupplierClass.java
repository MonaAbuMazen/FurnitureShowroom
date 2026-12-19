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
        
        setSupplierName(supplier_name);
        setSupplierPhone(supplier_phone);
        setSupplierEmailAddress(supplier_email_address);
        setSupplierCity(supplier_city);
        setSupplierStreet(supplier_street);
        setSupplierTaxNumber(supplier_tax_number);
        
    }
    
    public void setSupplierId(int supplier_id){
        
    if(supplier_id <= 0)
                throw new IllegalArgumentException("Supplier ID must not be negative or zero");
    
    this.supplier_id = supplier_id;

    }

    public int getSupplierId(){

        return supplier_id;

    }

    public void setSupplierName(String supplier_name){

        if(supplier_name == null || supplier_name.isEmpty())   
            throw new IllegalArgumentException("Supplier Name is required");

        if(!supplier_name.matches("[\\p{L}\\d _.'&-]+"))
            throw new IllegalArgumentException("Supplier Name must not contain digits or symbols");

        Validator.checkLength(supplier_name, 30, "Supplier name");

        this.supplier_name = supplier_name;

    }

    public String getSupplierName(){

        return supplier_name;

    }
    
    public void setSupplierPhone(String supplier_phone){

        if(supplier_phone == null || supplier_phone.isEmpty())   
            throw new IllegalArgumentException("Supplier Phone is required");   

        if(!supplier_phone.matches("\\d{9,10}"))
            throw new IllegalArgumentException("Supplier Phone must be 9-10 digits");

        this.supplier_phone = supplier_phone;

    }

    public String getSupplierPhone(){

        return supplier_phone;

    }

    public void setSupplierEmailAddress(String supplier_email_address){

        if(supplier_email_address == null || supplier_email_address.isEmpty()){
            this.supplier_email_address = null;
            return;
        }

        if(!supplier_email_address.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$"))
            throw new IllegalArgumentException("Invalid Email Address");

        Validator.checkLength(supplier_email_address, 50, "Supplier email");
        
        this.supplier_email_address = supplier_email_address;

}

    public String getSupplierEmailAddress(){

        return supplier_email_address;

    }

    public void setSupplierCity(String supplier_city){

        if(supplier_city == null || supplier_city.isEmpty())
            throw new IllegalArgumentException("Supplier City is required");

        if(!supplier_city.matches("[\\p{L} .'-]+"))
            throw new IllegalArgumentException("Supplier City must not contain digits or symbols");

        Validator.checkLength(supplier_city, 30, "Supplier city");

        this.supplier_city = supplier_city;

    }

    public String getSupplierCity(){

        return supplier_city;

    }

    public void setSupplierStreet(String supplier_street){

        if(supplier_street == null || supplier_street.isEmpty())
            throw new IllegalArgumentException("Supplier street is required");

        if(!supplier_street.matches("[\\p{L}\\d _.,'/-]+"))
            throw new IllegalArgumentException("Supplier street must not contain digits or symbols");

        Validator.checkLength(supplier_street, 30, "Supplier street");
                
        this.supplier_street = supplier_street;

    }

    public String getSupplierStreet(){

        return supplier_street;

    }

    public void setSupplierTaxNumber(String supplier_tax_number){

        if(supplier_tax_number == null || supplier_tax_number.isEmpty())   
            throw new IllegalArgumentException("Supplier Tax Number is required");   

        if(!supplier_tax_number.matches("\\d{9,10}"))
            throw new IllegalArgumentException("Supplier Tax Number must be 9-10 digits");

        this.supplier_tax_number = supplier_tax_number;

    }

    public String getSupplierTaxNumber(){

        return supplier_tax_number;

    }
    
    @Override
    public String toString(){
        
        return supplier_id + " - " + supplier_name;
    
    }
    
}
