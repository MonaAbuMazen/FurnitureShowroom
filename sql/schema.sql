--create statements

CREATE DOMAIN name_type AS VARCHAR(30) NOT NULL;
CREATE DOMAIN address_type AS VARCHAR(30);
CREATE DOMAIN color_type AS VARCHAR(15) NOT NULL;
CREATE DOMAIN size_type AS VARCHAR(30) NOT NULL;
CREATE DOMAIN quantity_type AS INT NOT NULL;
CREATE DOMAIN phone_type AS VARCHAR(15) NOT NULL;

CREATE TABLE SUPPLIER (
    supplier_id SERIAL PRIMARY KEY,
    supplier_first VARCHAR(30),
    supplier_middle VARCHAR(30),
    supplier_last VARCHAR(30),
    supplier_phone VARCHAR(15) NOT NULL,
    supplier_email_address VARCHAR(50),
    supplier_city VARCHAR(30) NOT NULL,
    supplier_street VARCHAR(30) NOT NULL,
    supplier_tax_number VARCHAR(15) UNIQUE NOT NULL
);

CREATE TABLE FURNITURE (
    furniture_id SERIAL PRIMARY KEY,
    furniture_color VARCHAR(15) NOT NULL,
    furniture_size VARCHAR(30) NOT NULL,
    furniture_category VARCHAR(30) NOT NULL,
    furniture_section VARCHAR(15) NOT NULL
);

CREATE TABLE SUPPLYMENT (
    supplyment_id SERIAL PRIMARY KEY,
    supplier_id INT NOT NULL,
    furniture_id INT NOT NULL,
    request_date DATE,
    supplyment_date DATE,
    supplyment_color VARCHAR(15) NOT NULL,
    supplyment_size VARCHAR(30) NOT NULL,
    supplyment_quantity VARCHAR(15) NOT NULL,
    furniture_purchase_price INT NOT NULL,
    FOREIGN KEY (supplier_id) REFERENCES SUPPLIER(supplier_id),
    FOREIGN KEY (furniture_id) REFERENCES FURNITURE(furniture_id)
);

CREATE TABLE WAREHOUSE (
    warehouse_id SERIAL PRIMARY KEY,
    warehouse_city VARCHAR(30) NOT NULL,
    warehouse_street VARCHAR(30) NOT NULL,
    warehouse_building_No INT NOT NULL,
    warehouse_phone VARCHAR(15) NOT NULL
);

CREATE TABLE INVENTORY (
    inventory_id SERIAL PRIMARY KEY,
    furniture_id INT NOT NULL,
    warehouse_id INT NOT NULL,
    inventory_color VARCHAR(15) NOT NULL,
    inventory_size VARCHAR(30) NOT NULL,
    inventory_current_quantity INT NOT NULL,
    inventory_selling_price INT NOT NULL,
    FOREIGN KEY (furniture_id) REFERENCES FURNITURE(furniture_id),
    FOREIGN KEY (warehouse_id) REFERENCES WAREHOUSE(warehouse_id)
);

CREATE TABLE CUSTOMER (
    customer_id SERIAL PRIMARY KEY,
    customer_first VARCHAR(30),
    customer_middle VARCHAR(30),
    Ccustomer_last VARCHAR(30),
    customer_primary_phone VARCHAR(15) NOT NULL,
    customer_secondary_phone VARCHAR(15)
);

CREATE TABLE ORDERS (
    order_id SERIAL PRIMARY KEY,
    customer_id INT NOT NULL,
    order_date DATE,
    order_payment_type VARCHAR(15) NOT NULL,
    order_receiving_type VARCHAR(15) NOT NULL,
    order_receipt_number INT UNIQUE,
    discount_rate NUMERIC(5,4),
    FOREIGN KEY (customer_id) REFERENCES CUSTOMER(customer_id)
);

CREATE TABLE ORDER_DETAILS (
    furniture_id INT NOT NULL,
    order_id INT NOT NULL,
    ordered_color VARCHAR(15) NOT NULL,
    ordered_size VARCHAR(30) NOT NULL,
    ordered_quantity INT NOT NULL,
    PRIMARY KEY (furniture_id, order_id, ordered_color, ordered_size),
    FOREIGN KEY (furniture_id) REFERENCES FURNITURE(furniture_id),
    FOREIGN KEY (order_id) REFERENCES ORDERS(order_id)
);

CREATE TABLE INSTALLMENT (
    installment_id SERIAL PRIMARY KEY,
    total_installments INT NOT NULL,
    down_payment INT NOT NULL,
    installment_payment_status VARCHAR(10) NOT NULL,
    final_date_due DATE NOT NULL
);

CREATE TABLE INSTALLMENT_PAYMENT (
    installment_id INT NOT NULL,
    installment_payment_number INT,
    FOREIGN KEY (installment_id) REFERENCES INSTALLMENT(installment_id),
    PRIMARY KEY (installment_id, installment_payment_number)
);

CREATE TABLE DELIVERY_ORDER (
    delivery_id SERIAL PRIMARY KEY,
    order_id INT NOT NULL,
    FOREIGN KEY (order_id) REFERENCES ORDERS(order_id)
);

CREATE TABLE EMPLOYEE (
    employee_id SERIAL PRIMARY KEY,
    employee_first_name name_type,
    employee_middle_name name_type,
    employee_last_name name_type,
    employee_city address_type,
    employee_street address_type,
    employee_building_No INT,
    employee_email_address VARCHAR(50) NOT NULL,
    employee_birth_date DATE,
    employee_hire_date DATE NOT NULL,
    employee_phone phone_type,
    employee_worked_hours INT NOT NULL,
    employee_hourly_rate INT NOT NULL
);

CREATE TABLE DELIVERY_STAFF (
    delivery_staff_role VARCHAR(30) NOT NULL,
    employee_id INT NOT NULL,
    delivery_van_license VARCHAR(30) NOT NULL,
    FOREIGN KEY (employee_id) REFERENCES EMPLOYEE(employee_id),
    PRIMARY KEY (employee_id, delivery_staff_role)
);

CREATE TABLE DELIVERY (
    delivery_id INT NOT NULL,
    employee_id INT NOT NULL,
    delivery_date DATE,
    delivery_city address_type NOT NULL,
    delivery_street address_type NOT NULL,
    delivery_building_No INT NOT NULL,
    delivery_floor_No INT NOT NULL,
    delivery_status VARCHAR(10) NOT NULL,
    FOREIGN KEY (employee_id) REFERENCES EMPLOYEE(employee_id),
    FOREIGN KEY (delivery_id) REFERENCES DELIVERY_ORDER(delivery_id),
    PRIMARY KEY (delivery_id, employee_id)
);

CREATE TABLE WAREHOUSE_KEEPER (
    warehouse_keeper_number SERIAL NOT NULL,
    employee_id INT NOT NULL,
    FOREIGN KEY (employee_id) REFERENCES EMPLOYEE(employee_id),
    PRIMARY KEY (warehouse_keeper_number)
);

CREATE TABLE SALES_ASSISTANT (
    sales_assistant_section VARCHAR(30) NOT NULL,
    employee_id INT NOT NULL,
    FOREIGN KEY (employee_id) REFERENCES EMPLOYEE(employee_id),
    PRIMARY KEY (employee_id, sales_assistant_section)
);

CREATE TABLE ACCOUNTANT (
    accountant_role VARCHAR(30) NOT NULL,
    employee_id INT NOT NULL,
    FOREIGN KEY (employee_id) REFERENCES EMPLOYEE(employee_id),
    PRIMARY KEY (employee_id, accountant_role)
);

CREATE TABLE MANAGER (
    manager_number SERIAL NOT NULL,
    manager_office_number INT NOT NULL,
    employee_id INT NOT NULL,
    FOREIGN KEY (employee_id) REFERENCES EMPLOYEE(employee_id),
    PRIMARY KEY (manager_number)
);

--alter statements

ALTER TABLE SUPPLIER RENAME COLUMN supplier_first TO supplier_name;
ALTER TABLE SUPPLIER ALTER COLUMN supplier_name TYPE name_type;
ALTER TABLE SUPPLIER ALTER COLUMN supplier_name SET NOT NULL;
ALTER TABLE SUPPLIER DROP COLUMN supplier_middle;
ALTER TABLE SUPPLIER DROP COLUMN supplier_last;
ALTER TABLE SUPPLIER ALTER COLUMN supplier_phone TYPE phone_type;
ALTER TABLE SUPPLIER ALTER COLUMN supplier_city TYPE address_type;
ALTER TABLE SUPPLIER ALTER COLUMN supplier_street TYPE address_type;
ALTER TABLE SUPPLIER ADD CONSTRAINT uq_supplier_phone UNIQUE (supplier_phone);

ALTER TABLE FURNITURE ALTER COLUMN furniture_color TYPE color_type;
ALTER TABLE FURNITURE ALTER COLUMN furniture_size TYPE size_type;

ALTER TABLE FURNITURE ADD CHECK (
    (furniture_section = 'Bedroom' AND furniture_category IN ('Kids Bed', 'Adult Bed', 'Wardrobe', 'Nightstand'))
    OR (furniture_section = 'Dining Room' AND furniture_category IN ('Dining Table', 'Dining Chairs', 'Dining Set', 'Kitchen Cabinet Set'))
    OR (furniture_section = 'Living Room' AND furniture_category IN ('Sofa Set', 'Coffee Table'))
);

ALTER TABLE FURNITURE ADD CHECK (
    (furniture_category IN ('Kids Bed', 'Adult Bed') AND furniture_size IN ('Single', 'Double', 'Queen', 'King'))
    OR (furniture_category = 'Wardrobe' AND furniture_size IN ('2-Door', '3-Door', '4-Door'))
    OR (furniture_category IN ('Sofa Set', 'Dining Set', 'Dining Table') AND furniture_size IN ('4-Seater', '6-Seater', '7-Seater', '8-Seater', 'L-Shape'))
    OR (furniture_category IN ('Nightstand', 'Dining Chairs', 'Kitchen Cabinet Set', 'Coffee Table') AND furniture_size IN ('Small', 'Medium', 'Large', 'Standard'))
);

ALTER TABLE SUPPLYMENT RENAME COLUMN supplyment_color TO supplied_color;
ALTER TABLE SUPPLYMENT RENAME COLUMN supplyment_date TO supply_date;
ALTER TABLE SUPPLYMENT ALTER COLUMN supplied_color TYPE color_type;
ALTER TABLE SUPPLYMENT RENAME COLUMN supplyment_size TO supplied_size;
ALTER TABLE SUPPLYMENT ALTER COLUMN supplied_size TYPE size_type;
ALTER TABLE SUPPLYMENT RENAME COLUMN supplyment_quantity TO supplied_quantity;
ALTER TABLE SUPPLYMENT ALTER COLUMN supplied_quantity TYPE quantity_type USING supplied_quantity::quantity_type;
ALTER TABLE SUPPLYMENT ADD CHECK (supplied_quantity >= 0);
ALTER TABLE SUPPLYMENT ALTER COLUMN furniture_purchase_price TYPE NUMERIC(10,2);

ALTER TABLE WAREHOUSE ALTER COLUMN warehouse_city TYPE address_type;
ALTER TABLE WAREHOUSE ALTER COLUMN warehouse_street TYPE address_type;
ALTER TABLE WAREHOUSE ALTER COLUMN warehouse_phone TYPE phone_type;
ALTER TABLE WAREHOUSE ADD CONSTRAINT uq_warehouse_phone UNIQUE (warehouse_phone);

ALTER TABLE INVENTORY ALTER COLUMN inventory_color TYPE color_type;
ALTER TABLE INVENTORY ALTER COLUMN inventory_size TYPE size_type;
ALTER TABLE INVENTORY DROP COLUMN inventory_current_quantity;
ALTER TABLE INVENTORY ALTER COLUMN inventory_selling_price TYPE NUMERIC(10,2);
ALTER TABLE INVENTORY DROP CONSTRAINT IF EXISTS uq_inventory;
ALTER TABLE INVENTORY ADD CONSTRAINT uq_inventory UNIQUE
    (furniture_id, inventory_color, inventory_size);

ALTER TABLE CUSTOMER RENAME COLUMN customer_first TO customer_first_name;
ALTER TABLE CUSTOMER ALTER COLUMN customer_first_name TYPE name_type;
ALTER TABLE CUSTOMER RENAME COLUMN customer_middle TO customer_middle_name;
ALTER TABLE CUSTOMER ALTER COLUMN customer_middle_name TYPE name_type;
ALTER TABLE CUSTOMER RENAME COLUMN Ccustomer_last TO customer_last_name;
ALTER TABLE CUSTOMER ALTER COLUMN customer_last_name TYPE name_type;
ALTER TABLE CUSTOMER ALTER COLUMN customer_primary_phone TYPE phone_type;

ALTER TABLE ORDERS DROP COLUMN order_receipt_number;
ALTER TABLE ORDERS ALTER COLUMN discount_rate TYPE NUMERIC(10,3);
ALTER TABLE ORDERS ADD CHECK (order_payment_type IN ('Cash', 'Installment'));
ALTER TABLE ORDERS ADD CHECK (order_receiving_type IN ('Pickup', 'Delivery'));

ALTER TABLE ORDER_DETAILS ALTER COLUMN ordered_color TYPE color_type;
ALTER TABLE ORDER_DETAILS ALTER COLUMN ordered_size TYPE size_type;
ALTER TABLE ORDER_DETAILS ALTER COLUMN ordered_quantity TYPE quantity_type;
ALTER TABLE ORDER_DETAILS ADD COLUMN warehouse_id INT REFERENCES WAREHOUSE(warehouse_id);
ALTER TABLE ORDER_DETAILS ALTER COLUMN warehouse_id SET NOT NULL;

ALTER TABLE INSTALLMENT ADD COLUMN order_id INT NOT NULL UNIQUE;
ALTER TABLE INSTALLMENT ADD FOREIGN KEY (order_id) REFERENCES ORDERS(order_id);
ALTER TABLE INSTALLMENT RENAME COLUMN installment_payment_status TO installment_status;
ALTER TABLE INSTALLMENT ADD CHECK (installment_status IN ('Active', 'Completed', 'Overdue'));

ALTER TABLE INSTALLMENT_PAYMENT ADD COLUMN payment_date DATE;

ALTER TABLE DELIVERY_ORDER ADD CONSTRAINT uq_delivery_order_order UNIQUE (order_id);
ALTER TABLE DELIVERY ADD CHECK (delivery_status IN ('Pending', 'Delivered'));
ALTER TABLE DELIVERY_STAFF ADD CHECK (delivery_staff_role IN ('Driver', 'Helper'));

ALTER TABLE EMPLOYEE ADD COLUMN username VARCHAR(30) UNIQUE;
ALTER TABLE EMPLOYEE ADD COLUMN password VARCHAR(50);

ALTER TABLE SALES_ASSISTANT ADD CHECK (sales_assistant_section IN ('Bedroom', 'Dining Room', 'Living Room'));
ALTER TABLE ACCOUNTANT ADD CHECK (accountant_role IN ('Customer Accountant', 'Supplyment Accountant'));

ALTER TABLE FURNITURE DROP CONSTRAINT IF EXISTS furniture_check1;
ALTER TABLE FURNITURE DROP CONSTRAINT IF EXISTS furniture_check;
ALTER TABLE FURNITURE DROP COLUMN furniture_size;
ALTER TABLE FURNITURE DROP COLUMN furniture_color;
ALTER TABLE FURNITURE ADD CONSTRAINT furniture_check CHECK (
    (furniture_section = 'Bedroom' AND furniture_category IN ('Kids Bed', 'Adult Bed', 'Wardrobe', 'NightStand'))
    OR (furniture_section = 'Dining Room' AND furniture_category IN ('Dining Table', 'Dining Chairs', 'Dining Set', 'Kitchen Cabinet Set'))
    OR (furniture_section = 'Living Room' AND furniture_category IN ('Sofa Set', 'Coffee Table'))
);
ALTER TABLE FURNITURE ADD CONSTRAINT uq_furniture UNIQUE (furniture_category, furniture_section);

ALTER TABLE SUPPLYMENT ADD COLUMN warehouse_id INT REFERENCES WAREHOUSE(warehouse_id);
ALTER TABLE SUPPLYMENT ALTER COLUMN warehouse_id SET NOT NULL;

ALTER TABLE INVENTORY DROP CONSTRAINT IF EXISTS uq_inventory;
ALTER TABLE INVENTORY ADD CONSTRAINT uq_inventory UNIQUE
    (furniture_id, warehouse_id, inventory_color, inventory_size);

CREATE OR REPLACE FUNCTION add_inventory_row() RETURNS trigger AS $$
BEGIN
    INSERT INTO INVENTORY
        (furniture_id, warehouse_id, inventory_color, inventory_size, inventory_selling_price)
    VALUES
        (NEW.furniture_id, NEW.warehouse_id, NEW.supplied_color, NEW.supplied_size,
         CEIL(NEW.furniture_purchase_price * 1.3))
    ON CONFLICT (furniture_id, warehouse_id, inventory_color, inventory_size) DO NOTHING;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

DROP TRIGGER IF EXISTS trg_add_inventory ON SUPPLYMENT;
CREATE TRIGGER trg_add_inventory
AFTER INSERT OR UPDATE ON SUPPLYMENT
FOR EACH ROW EXECUTE FUNCTION add_inventory_row();

--insert statements

INSERT INTO SUPPLIER (supplier_name, supplier_phone, supplier_email_address,
                      supplier_city, supplier_street, supplier_tax_number) VALUES
('The Modern House',   '0522334455', 'modern@gmail.com',       'Nablus',   'Al_Quds_Street',     '500002211'),
('Al_Noor_Furniture',  '0522334400', 'alnoor@gmail.com',       'Hebron',   'Ebrahimi_Street',    '544442211'),
('Furniture_Kingdom',  '0577334455', 'fur_kingdom@gmail.com',  'Nablus',   'Hai_Alzahrah',       '500002200'),
('Carpentry_Workshop', '0598334455', 'carpentry@gmail.com',    'Jenin',    'Al_Aqsa_Street',     '330002211'),
('Woodshop',           '0598377755', 'woodshop@gmail.com',     'Qalqilya', 'City_Center_Street', '440002211');

INSERT INTO FURNITURE (furniture_category, furniture_section) VALUES
('Kids Bed',           'Bedroom'),
('Coffee Table',       'Living Room'),
('Sofa Set',           'Living Room'),
('Wardrobe',           'Bedroom'),
('Dining Set',         'Dining Room'),
('Adult Bed',          'Bedroom'),
('Dining Table',       'Dining Room'),
('NightStand',         'Bedroom'),
('Dining Chairs',      'Dining Room'),
('Kitchen Cabinet Set','Dining Room');

INSERT INTO WAREHOUSE (warehouse_city, warehouse_street, warehouse_building_No, warehouse_phone) VALUES
('Nablus',   'Al_Aqsa',      5,  '0568888881'),
('Jenin',    'Al_Zaitoona', 11, '0568888882'),
('Hebron',   'Al_Quds',      4, '0568888883'),
('Nablus',   'Al_Hayah',     5, '0568888884'),
('Ramallah', 'Al_Zahrah',   17, '0568888885');

INSERT INTO CUSTOMER (customer_first_name, customer_middle_name, customer_last_name,
                      customer_primary_phone, customer_secondary_phone) VALUES
('Ahmad',  'Mohammad', 'Saleh',   '0599112233', '0569112233'),
('Lina',   'Tariq',    'Mansour', '0599223344', NULL),
('Yousef', 'Ibrahim',  'Haddad',  '0599334455', '0529334455'),
('Noor',   'Khaled',   'Qasem',   '0599445566', NULL),
('Omar',   'Samir',    'Darwish', '0599556677', '0569556677');

INSERT INTO EMPLOYEE (employee_first_name, employee_middle_name, employee_last_name,
                      employee_city, employee_street, employee_building_No,
                      employee_email_address, employee_birth_date, employee_hire_date,
                      employee_phone, employee_worked_hours, employee_hourly_rate) VALUES
('Layla',  'Ahmad',  'Hamdan',  'Nablus',   'Al_Quds_Street', 12, 'layla.h@showroom.com',  '1995-03-14', '2022-01-10', '0591111101', 176, 25),
('Omar',   'Khaled', 'Saleh',   'Nablus',   'Rafidia',         7, 'omar.s@showroom.com',   '1992-07-21', '2021-05-03', '0591111102', 180, 26),
('Huda',   'Yousef', 'Nasser',  'Ramallah', 'Al_Irsal',        3, 'huda.n@showroom.com',   '1988-11-02', '2019-09-01', '0591111103', 160, 40),
('Samer',  'Ali',    'Qasem',   'Jenin',    'Al_Aqsa_Street',  9, 'samer.q@showroom.com',  '1996-01-30', '2023-02-15', '0591111104', 190, 20),
('Tareq',  'Omar',   'Zaid',    'Hebron',   'Ein_Sara',       15, 'tareq.z@showroom.com',  '1994-05-18', '2022-08-22', '0591111105', 185, 20),
('Yazan',  'Majed',  'Odeh',    'Nablus',   'Al_Maajeen',      4, 'yazan.o@showroom.com',  '1999-09-09', '2024-03-01', '0591111106', 170, 18),
('Khaled', 'Nabil',  'Haddad',  'Hebron',   'Al_Salam',       21, 'khaled.h@showroom.com', '1990-12-25', '2020-06-12', '0591111107', 176, 22),
('Rami',   'Fadi',   'Mansour', 'Ramallah', 'Al_Masyoun',      6, 'rami.m@showroom.com',   '1993-04-04', '2021-11-30', '0591111108', 176, 22),
('Dana',   'Sami',   'Barakat', 'Nablus',   'Al_Hayah',        8, 'dana.b@showroom.com',  '1997-08-16', '2023-07-05', '0591111109', 168, 23),
('Nour',   'Adel',   'Khalil',  'Jenin',    'Al_Zaitoona',    14, 'nour.k@showroom.com',  '1998-02-27', '2024-01-20', '0591111110', 168, 23);

UPDATE EMPLOYEE SET username = 'sales',      password = '1234' WHERE employee_id = 1;
UPDATE EMPLOYEE SET username = 'purchasing', password = '1234' WHERE employee_id = 2;
UPDATE EMPLOYEE SET username = 'manager',    password = '1234' WHERE employee_id = 3;

INSERT INTO ACCOUNTANT (accountant_role, employee_id) VALUES
('Customer Accountant', 1),
('Supplyment Accountant', 2);

INSERT INTO MANAGER (manager_office_number, employee_id) VALUES (101, 3);

INSERT INTO DELIVERY_STAFF (delivery_staff_role, employee_id, delivery_van_license) VALUES
('Driver', 4, 'VAN-1001'),
('Driver', 5, 'VAN-1001'),
('Helper', 6, 'VAN-1001');

INSERT INTO WAREHOUSE_KEEPER (employee_id) VALUES (7), (8);

INSERT INTO SALES_ASSISTANT (sales_assistant_section, employee_id) VALUES
('Bedroom', 9),
('Living Room', 10);
---------------------------------------------------------------------------------
--20/12/2026
/*
 * Employee Role Correction:
 * Removed incorrect role assignments that caused all three
 * accounts to be identified as Managers during login.
 *
 * Correct assignments:
 * - sales      -> Customer Accountant
 * - purchasing -> Supplyment Accountant
 * - manager    -> Manager
 *
 * Employee records and login credentials were not modified.
 */

DELETE FROM MANAGER
WHERE employee_id IN (1, 2);

DELETE FROM ACCOUNTANT
WHERE employee_id = 3;

DELETE FROM SALES_ASSISTANT
WHERE employee_id IN (1, 2, 3);

DELETE FROM WAREHOUSE_KEEPER
WHERE employee_id IN (1, 2, 3);

DELETE FROM DELIVERY_STAFF
WHERE employee_id IN (1, 2, 3);
--------------------------------------------------------------------------
INSERT INTO SUPPLYMENT (supplier_id, furniture_id, warehouse_id, request_date, supply_date,
                        supplied_color, supplied_size, supplied_quantity, furniture_purchase_price) VALUES
(1, 1, 1, '2026-02-08', '2026-02-15', 'brown', 'Single',   50, 10000.00),
(1, 1, 2, '2026-02-10', '2026-02-18', 'brown', 'Single',   20, 10200.00),
(2, 2, 2, '2026-02-18', '2026-02-20', 'black', 'Medium',   10,  7000.00),
(2, 3, 1, '2026-03-03', '2026-03-15', 'brown', '7-Seater', 22,  8500.00),
(4, 4, 3, '2026-07-17', '2026-08-15', 'white', '3-Door',   35,  3000.00),
(3, 5, 4, '2026-08-08', '2026-09-20', 'white', '6-Seater', 10, 25000.00);

INSERT INTO ORDERS (customer_id, order_date, order_payment_type, order_receiving_type, discount_rate) VALUES
(1, '2026-03-01', 'Installment', 'Delivery', 0.000),
(2, '2026-03-05', 'Cash',        'Pickup',   0.000),
(3, '2026-03-10', 'Installment', 'Delivery', 0.000),
(4, '2026-03-14', 'Cash',        'Delivery', 0.025),
(5, '2026-03-20', 'Installment', 'Pickup',   0.000);

INSERT INTO ORDER_DETAILS (furniture_id, order_id, ordered_color, ordered_size,
                           ordered_quantity, warehouse_id) VALUES
(1, 1, 'brown', 'Single',   1, 1),
(2, 2, 'black', 'Medium',   2, 2),
(3, 3, 'brown', '7-Seater', 1, 1),
(4, 4, 'white', '3-Door',   4, 3),
(5, 5, 'white', '6-Seater', 1, 4);

-- INSTALLMENT DATA

INSERT INTO INSTALLMENT (
    total_installments,
    down_payment,
    installment_status,
    final_date_due,
    order_id
) VALUES
(6,  3000,  'Overdue', '2026-09-01', 1),
(12, 4000,  'Active',  '2027-03-10', 3),
(4,  10000, 'Overdue', '2026-07-20', 5);


-- INSTALLMENT PAYMENT DATA

INSERT INTO INSTALLMENT_PAYMENT (
    installment_id,
    installment_payment_number,
    payment_date
) VALUES
(1, 1, '2026-09-01'),
(1, 2, '2026-09-02'),
(2, 1, '2026-09-03'),
(3, 1, '2026-09-04');


-- DELIVERY ORDER DATA

INSERT INTO DELIVERY_ORDER (order_id)
VALUES (1), (3), (4);


-- DELIVERY DATA
-- Each delivery is assigned to the three members
-- of the same delivery team.

INSERT INTO DELIVERY (
    delivery_id,
    employee_id,
    delivery_date,
    delivery_city,
    delivery_street,
    delivery_building_No,
    delivery_floor_No,
    delivery_status
) VALUES
(1, 4, '2026-03-03', 'Nablus',   'Al_Quds',    12, 2, 'Delivered'),
(1, 5, '2026-03-03', 'Nablus',   'Al_Quds',    12, 2, 'Delivered'),
(1, 6, '2026-03-03', 'Nablus',   'Al_Quds',    12, 2, 'Delivered'),

(2, 4, '2026-03-12', 'Ramallah', 'Rukab',      21, 4, 'Pending'),
(2, 5, '2026-03-12', 'Ramallah', 'Rukab',      21, 4, 'Pending'),
(2, 6, '2026-03-12', 'Ramallah', 'Rukab',      21, 4, 'Pending'),

(3, 4, '2026-03-15', 'Jenin',    'Cinema_St',   9, 3, 'Pending'),
(3, 5, '2026-03-15', 'Jenin',    'Cinema_St',   9, 3, 'Pending'),
(3, 6, '2026-03-15', 'Jenin',    'Cinema_St',   9, 3, 'Pending');