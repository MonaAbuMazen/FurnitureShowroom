package com.mycompany.furnitureshowroom.classes;

import java.time.LocalDate;

public class DeliveryClass {

    private int deliveryId;
    private int employeeId;
    private LocalDate deliveryDate;
    private String deliveryCity;
    private String deliveryStreet;
    private int deliveryBuildingNo;
    private int deliveryFloorNo;
    private String deliveryStatus;

    public DeliveryClass() {
    }

    public DeliveryClass(int deliveryId, int employeeId,
            LocalDate deliveryDate, String deliveryCity,
            String deliveryStreet, int deliveryBuildingNo,
            int deliveryFloorNo, String deliveryStatus) {

        this.deliveryId = deliveryId;
        this.employeeId = employeeId;
        this.deliveryDate = deliveryDate;
        this.deliveryCity = deliveryCity;
        this.deliveryStreet = deliveryStreet;
        this.deliveryBuildingNo = deliveryBuildingNo;
        this.deliveryFloorNo = deliveryFloorNo;
        this.deliveryStatus = deliveryStatus;
    }

    public int getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(int deliveryId) {
        this.deliveryId = deliveryId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getDeliveryCity() {
        return deliveryCity;
    }

    public void setDeliveryCity(String deliveryCity) {
        this.deliveryCity = deliveryCity;
    }

    public String getDeliveryStreet() {
        return deliveryStreet;
    }

    public void setDeliveryStreet(String deliveryStreet) {
        this.deliveryStreet = deliveryStreet;
    }

    public int getDeliveryBuildingNo() {
        return deliveryBuildingNo;
    }

    public void setDeliveryBuildingNo(int deliveryBuildingNo) {
        this.deliveryBuildingNo = deliveryBuildingNo;
    }

    public int getDeliveryFloorNo() {
        return deliveryFloorNo;
    }

    public void setDeliveryFloorNo(int deliveryFloorNo) {
        this.deliveryFloorNo = deliveryFloorNo;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }
}