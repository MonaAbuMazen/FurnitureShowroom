package com.mycompany.furnitureshowroom.classes;

public class DeliveryStaffClass extends EmployeeClass {

    private String deliveryStaffRole;
    private String deliveryVanLicense;

    // Default constructor for database retrieval.
    public DeliveryStaffClass() {
        super();
    }

    // Constructor used when creating a delivery staff member
    // from an existing employee.
    public DeliveryStaffClass(
            EmployeeClass employee,
            String role,
            String vanLicense) {

        super(employee);

        setDeliveryStaffRole(role);
        setDeliveryVanLicense(vanLicense);
    }

    // Constructor compatible with the database-oriented version.
    public DeliveryStaffClass(
            String role,
            int employeeId,
            String vanLicense) {

        super();

        setEmployeeId(employeeId);
        setDeliveryStaffRole(role);
        setDeliveryVanLicense(vanLicense);
    }

    public void setDeliveryStaffRole(String role) {

        if (role == null || role.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Delivery Role is required"
            );
        }

        if (!role.matches("[\\p{L} ]+")) {
            throw new IllegalArgumentException(
                    "Delivery Role must contain letters only"
            );
        }

        this.deliveryStaffRole = role;
    }

    public String getDeliveryStaffRole() {
        return deliveryStaffRole;
    }

    public void setDeliveryVanLicense(String vanLicense) {

        if (vanLicense == null || vanLicense.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Van License is required"
            );
        }

        if (!vanLicense.matches("[\\p{L}\\d -]+")) {
            throw new IllegalArgumentException(
                    "Van License must not contain symbols"
            );
        }

        this.deliveryVanLicense = vanLicense;
    }

    public String getDeliveryVanLicense() {
        return deliveryVanLicense;
    }
}