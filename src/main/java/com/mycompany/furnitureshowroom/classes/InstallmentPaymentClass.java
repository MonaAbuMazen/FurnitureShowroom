
package com.mycompany.furnitureshowroom.classes;

import java.time.LocalDate;

public class InstallmentPaymentClass {

    private int installmentId;
    private int installmentPaymentNumber;
    private LocalDate paymentDate;

    public InstallmentPaymentClass() {
        this.paymentDate = LocalDate.now();
    }

    public InstallmentPaymentClass(int installmentId,
            int installmentPaymentNumber) {

        this.installmentId = installmentId;
        this.installmentPaymentNumber = installmentPaymentNumber;
        this.paymentDate = LocalDate.now();
    }

    public InstallmentPaymentClass(int installmentId,
            int installmentPaymentNumber, LocalDate paymentDate) {

        this.installmentId = installmentId;
        this.installmentPaymentNumber = installmentPaymentNumber;
        this.paymentDate = paymentDate;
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

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }
}
