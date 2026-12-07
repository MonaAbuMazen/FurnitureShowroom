package com.mycompany.furnitureshowroom.classes;

public class InstallmentPaymentClass {

    private int installmentId;
    private int installmentPaymentNumber;

    public InstallmentPaymentClass() {
    }

    public InstallmentPaymentClass(int installmentId,
            int installmentPaymentNumber) {

        this.installmentId = installmentId;
        this.installmentPaymentNumber = installmentPaymentNumber;
    }

    public int getInstallmentId() {
        return installmentId;
    }

    public void setInstallmentId(int installmentId) {
        this.installmentId = installmentId;
    }

    public int getInstallmentPaymentNumber() {
        return installmentPaymentNumber;
    }

    public void setInstallmentPaymentNumber(int installmentPaymentNumber) {
        this.installmentPaymentNumber = installmentPaymentNumber;
    }
}
