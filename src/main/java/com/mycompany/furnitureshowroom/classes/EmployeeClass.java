/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.classes;

/**
 *
 * @author Home
 */

import java.time.LocalDate;
import java.time.Period;

public class EmployeeClass {

    private int employee_id;
    private String employee_first_name;
    private String employee_middle_name;
    private String employee_last_name;
    private String employee_city;
    private String employee_street;
    private int employee_building_No;
    private String employee_email_address;
    private LocalDate employee_birth_date;
    private LocalDate employee_hire_date;
    private String employee_phone;
    private int employee_worked_hours;
    private int employee_hourly_rate;
    private String username;
    private String password;
    private String employee_type;     
    private String extra1;            
    private String extra2;            

    public EmployeeClass(){
        
    }

    // للقراءة من الداتا بيس (بدون فحص)
    public EmployeeClass(int employee_id, String first, String middle, String last, String city, String street,
                         int building_No, String email, LocalDate birth_date, LocalDate hire_date, String phone,
                         int worked_hours, int hourly_rate, String username, String password){

        this.employee_id = employee_id;
        this.employee_first_name = first;
        this.employee_middle_name = middle;
        this.employee_last_name = last;
        this.employee_city = city;
        this.employee_street = street;
        this.employee_building_No = building_No;
        this.employee_email_address = email;
        this.employee_birth_date = birth_date;
        this.employee_hire_date = hire_date;
        this.employee_phone = phone;
        this.employee_worked_hours = worked_hours;
        this.employee_hourly_rate = hourly_rate;
        this.username = username;
        this.password = password;
    
    }

    // للإضافة (مع فحص). الترتيب مهم: الميلاد قبل التعيين
    public EmployeeClass(String first, String middle, String last, String city, String street,
                         int building_No, String email, LocalDate birth_date, LocalDate hire_date, String phone,
                         int worked_hours, int hourly_rate, String username, String password){

        setEmployeeFirstName(first);
        setEmployeeMiddleName(middle);
        setEmployeeLastName(last);
        setEmployeeCity(city);
        setEmployeeStreet(street);
        setEmployeeBuildingNo(building_No);
        setEmployeeEmailAddress(email);
        setEmployeeBirthDate(birth_date);
        setEmployeeHireDate(hire_date);
        setEmployeePhone(phone);
        setEmployeeWorkedHours(worked_hours);
        setEmployeeHourlyRate(hourly_rate);
        setUsername(username);
        setPassword(password);
    
    }

    // لكلاسات الأبناء: ينسخ كل بيانات الأب
    public EmployeeClass(EmployeeClass e){

        this(e.employee_id, e.employee_first_name, e.employee_middle_name, e.employee_last_name,
             e.employee_city, e.employee_street, e.employee_building_No, e.employee_email_address,
             e.employee_birth_date, e.employee_hire_date, e.employee_phone,
             e.employee_worked_hours, e.employee_hourly_rate, e.username, e.password);
    
    }

    public int getAge(){

        if(employee_birth_date == null)
            return 0;

        return Period.between(employee_birth_date, LocalDate.now()).getYears();
    
    }

    public int getMonthlySalary(){

        return employee_worked_hours * employee_hourly_rate;
    
    }

    public void setEmployeeId(int employee_id){
        
        if(employee_id <= 0)
            throw new IllegalArgumentException("Employee ID must not be negative or zero");
        
        this.employee_id = employee_id;
    
    }
    
    public int getEmployeeId(){
        
        return employee_id;
    
    }

    public void setEmployeeFirstName(String name){
        
        Validator.checkLength(name, 30, "First name");

        this.employee_first_name = checkName(name, "First name");
    
    }
    
    public String getEmployeeFirstName(){
        
        return employee_first_name;
    
    }

    public void setEmployeeMiddleName(String name){
        
        Validator.checkLength(name, 30, "Middle name");

        this.employee_middle_name = checkName(name, "Middle name");
    
    }
    
    public String getEmployeeMiddleName(){ 
        
        return employee_middle_name; 
    
    }

    public void setEmployeeLastName(String name){
        
        Validator.checkLength(name, 30, "Last name");

        this.employee_last_name = checkName(name, "Last name");
    
    }
    
    public String getEmployeeLastName(){
        
        return employee_last_name; 
    
    }

    private String checkName(String name, String field){
        
        if(name == null || name.isEmpty())
            throw new IllegalArgumentException(field + " is required");
        
        if(!name.matches("[\\p{L} ]+"))
            throw new IllegalArgumentException(field + " must contain letters only");
        
        return name;
        
    }

    public void setEmployeeCity(String city){
        
        if(city == null || city.isEmpty())
            throw new IllegalArgumentException("City is required");
        
        if(!city.matches("[\\p{L}\\d _.'&-]+"))
            throw new IllegalArgumentException("City must not contain symbols");
        
        Validator.checkLength(city, 30, "City");

        this.employee_city = city;
    
    }
    public String getEmployeeCity(){ 
        
        return employee_city; 
    
    }

    public void setEmployeeStreet(String street){
        
        if(street == null || street.isEmpty())
            throw new IllegalArgumentException("Street is required");
        
        if(!street.matches("[\\p{L}\\d _.'&-]+"))
            throw new IllegalArgumentException("Street must not contain symbols");
        
        Validator.checkLength(street, 30, "Street");

        this.employee_street = street;
    
    }
    
    public String getEmployeeStreet(){ 
        
        return employee_street;
    
    }

    public void setEmployeeBuildingNo(int building_No){
       
        if(building_No == 0)
            throw new IllegalArgumentException("Building Number is required");
        
        if(building_No < 0)
            throw new IllegalArgumentException("Building Number must be greater than zero");
        
        this.employee_building_No = building_No;
    
    }
    
    public int getEmployeeBuildingNo(){
        
        return employee_building_No; 
    
    }

    public void setEmployeeEmailAddress(String email){
       
        if(email == null || email.isEmpty())
            throw new IllegalArgumentException("Email is required");
        
        if(!email.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$"))
            throw new IllegalArgumentException("Email format is not valid");
        
        Validator.checkLength(email, 50, "Email");

        this.employee_email_address = email;
    
    }
    
    public String getEmployeeEmailAddress(){
        
        return employee_email_address; 
    
    }

    public void setEmployeeBirthDate(LocalDate birth_date){
        
        if(birth_date != null){
            
            if(birth_date.isAfter(LocalDate.now()))
                throw new IllegalArgumentException("Birth Date cannot be in the future");
            
            if(Period.between(birth_date, LocalDate.now()).getYears() < 18)
                throw new IllegalArgumentException("Employee must be at least 18 years old");
        
        }
        
        this.employee_birth_date = birth_date;
    
    }
    
    public LocalDate getEmployeeBirthDate(){ 
        
        return employee_birth_date; 
    
    }

    public void setEmployeeHireDate(LocalDate hire_date){
        
        if(hire_date == null)
            throw new IllegalArgumentException("Hire Date is required");
        
        if(hire_date.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Hire Date cannot be in the future");
        
        if(employee_birth_date != null && hire_date.isBefore(employee_birth_date.plusYears(18)))
            throw new IllegalArgumentException("Employee must be at least 18 on the hire date");
        
        this.employee_hire_date = hire_date;
    
    }
    
    public LocalDate getEmployeeHireDate(){ 
        
        return employee_hire_date; 
    
    }

    public void setEmployeePhone(String phone){
        
        if(phone == null || phone.isEmpty())
            throw new IllegalArgumentException("Phone is required");
        
        if(!phone.matches("\\d{9,10}"))
            throw new IllegalArgumentException("Phone must be 9-10 digits");
        
        this.employee_phone = phone;
    
    }
    
    public String getEmployeePhone(){ 
        
        return employee_phone;
    
    }

    public void setEmployeeWorkedHours(int worked_hours){
        
        if(worked_hours < 0)
            throw new IllegalArgumentException("Worked Hours must not be negative");
       
        this.employee_worked_hours = worked_hours;
    
    }
    
    public int getEmployeeWorkedHours(){
        
        return employee_worked_hours; 
    
    }

    public void setEmployeeHourlyRate(int hourly_rate){
        
        if(hourly_rate == 0)
            throw new IllegalArgumentException("Hourly Rate is required");
        
        if(hourly_rate < 0)
            throw new IllegalArgumentException("Hourly Rate must be greater than zero");
        
        this.employee_hourly_rate = hourly_rate;
    
    }
    
    public int getEmployeeHourlyRate(){ 
        
        return employee_hourly_rate; 
    
    }

    // اختياريين: فاضي = null (مطلوبين فقط للمحاسب والمدير، والفحص بالبانل)
    public void setUsername(String username){
        
        if(username == null || username.isEmpty()){
            
            this.username = null;
            
            return;
        
        }
        
        if(!username.matches("[A-Za-z0-9_]{3,30}"))
            throw new IllegalArgumentException("Username must be 3-30 letters, digits or _");
       
        this.username = username;
    
    }
    
    public String getUsername(){ 
        
        return username; 
    
    }

    public void setPassword(String password){
        
        if(password == null || password.isEmpty()){
            
            this.password = null;
            
            return;
        
        }
        
        if(password.length() < 4)
            throw new IllegalArgumentException("Password must be at least 4 characters");
        
        this.password = password;
    
    }
    
    public String getPassword(){ 
        
        return password; 
    
    }
    
    public void setEmployeeType(String employee_type){ 
        
        this.employee_type = employee_type; 
    
    }
    
    public String getEmployeeType(){
        
        return employee_type; 
    
    }

    public void setExtra1(String extra1){ 
        
        this.extra1 = extra1; 
    
    }
    
    public String getExtra1(){
        
        return extra1; 
    
    }

    public void setExtra2(String extra2){ 
        
        this.extra2 = extra2; 
    
    }
    
    public String getExtra2(){ 
        
        return extra2; 
    
    }

    public String getEmployeeDetails(){

        if(employee_type == null)
            return "";

        switch(employee_type){
            case "Delivery Staff":    return extra1 + " / " + extra2;
            case "Warehouse Keeper":  return "Keeper No. " + extra1;
            case "Manager":           return "Office " + extra1;
            default:                  return extra1 == null ? "" : extra1;   // Sales Assistant, Accountant
        }
        
    }

}