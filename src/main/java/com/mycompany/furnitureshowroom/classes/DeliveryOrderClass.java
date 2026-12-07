package com.mycompany.furnitureshowroom.classes;

public class DeliveryOrderClass {

    private int deliveryId;
    private int orderId;

    public DeliveryOrderClass() {
    }

    public DeliveryOrderClass(int deliveryId, int orderId) {
        this.deliveryId = deliveryId;
        this.orderId = orderId;
    }

    public int getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(int deliveryId) {
        this.deliveryId = deliveryId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
}