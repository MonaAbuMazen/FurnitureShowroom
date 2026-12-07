package com.mycompany.furnitureshowroom.classes;

import java.time.LocalDate;

public class InstallmentClass {

    private int installmentId;
    private int totalInstallments;
    private int downPayment;
    private String installmentStatus;
    private LocalDate finalDateDue;
    private int orderId;

    public InstallmentClass() {
    }

    public InstallmentClass(int installmentId, int totalInstallments,
            int downPayment, String installmentStatus,
            LocalDate finalDateDue, int orderId) {

        this.installmentId = installmentId;
        this.totalInstallments = totalInstallments;
        this.downPayment = downPayment;
        this.installmentStatus = installmentStatus;
        this.finalDateDue = finalDateDue;
        this.orderId = orderId;
    }

    public int getInstallmentId() {
        return installmentId;
    }

    public void setInstallmentId(int installmentId) {
        this.installmentId = installmentId;
    }

    public int getTotalInstallments() {
        return totalInstallments;
    }

    public void setTotalInstallments(int totalInstallments) {
        this.totalInstallments = totalInstallments;
    }

    public int getDownPayment() {
        return downPayment;
    }

    public void setDownPayment(int downPayment) {
        this.downPayment = downPayment;
    }

    public String getInstallmentStatus() {
        return installmentStatus;
    }

    public void setInstallmentStatus(String installmentStatus) {
        this.installmentStatus = installmentStatus;
    }

    public LocalDate getFinalDateDue() {
        return finalDateDue;
    }

    public void setFinalDateDue(LocalDate finalDateDue) {
        this.finalDateDue = finalDateDue;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
}
