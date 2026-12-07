package com.mycompany.furnitureshowroom.classes;

public class OrderDetailsClass {

    private int furnitureId;
    private int orderId;
    private String orderedColor;
    private String orderedSize;
    private int orderedQuantity;

    public OrderDetailsClass() {
    }

    public OrderDetailsClass(int furnitureId, int orderId,
            String orderedColor, String orderedSize,
            int orderedQuantity) {

        this.furnitureId = furnitureId;
        this.orderId = orderId;
        this.orderedColor = orderedColor;
        this.orderedSize = orderedSize;
        this.orderedQuantity = orderedQuantity;
    }

    public int getFurnitureId() {
        return furnitureId;
    }

    public void setFurnitureId(int furnitureId) {
        this.furnitureId = furnitureId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getOrderedColor() {
        return orderedColor;
    }

    public void setOrderedColor(String orderedColor) {
        this.orderedColor = orderedColor;
    }

    public String getOrderedSize() {
        return orderedSize;
    }

    public void setOrderedSize(String orderedSize) {
        this.orderedSize = orderedSize;
    }

    public int getOrderedQuantity() {
        return orderedQuantity;
    }

    public void setOrderedQuantity(int orderedQuantity) {
        this.orderedQuantity = orderedQuantity;
    }
}