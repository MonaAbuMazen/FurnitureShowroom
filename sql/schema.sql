--create statements

CREATE DOMAIN name_type AS VARCHAR (30) NOT NULL;
CREATE DOMAIN address_type AS VARCHAR (30);
CREATE DOMAIN color_type AS VARCHAR (15) NOT NULL;
CREATE DOMAIN size_type AS VARCHAR (30) NOT NULL;   
CREATE DOMAIN quantity_type AS INT NOT NULL;
CREATE DOMAIN phone_type AS VARCHAR (15) NOT NULL;

CREATE TABLE SUPPLIER (

supplier_id SERIAL PRIMARY KEY,
supplier_first VARCHAR (30),
supplier_middle VARCHAR (30),
supplier_last VARCHAR (30),
supplier_phone VARCHAR (15) NOT NULL UNIQUE,
supplier_email_address VARCHAR (50),
supplier_city VARCHAR (30) NOT NULL,
supplier_street VARCHAR(30) NOT NULL,
supplier_tax_number VARCHAR(15) UNIQUE NOT NULL

);

CREATE TABLE FURNITURE (

furniture_id  SERIAL PRIMARY KEY,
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
supplyment_quantity VARChar(15) NOT NULL,
furniture_purchase_price INT NOT NULL,
FOREIGN KEY (supplier_id) REFERENCES SUPPLIER(supplier_id),
FOREIGN KEY (furniture_id) REFERENCES FURNITURE(furniture_id)

);

CREATE TABLE WAREHOUSE(

warehouse_id SERIAL PRIMARY KEY,
warehouse_city VARCHAR(30) NOT NULL,
warehouse_street VARCHAR(30) NOT NULL,
warehouse_building_No INT NOT NULL,
warehouse_phone VARCHAR(15) NOT NULL UNIQUE

);

CREATE TABLE INVENTORY(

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

CREATE TABLE CUSTOMER(

customer_id SERIAL PRIMARY KEY,
customer_first VARCHAR (30),
customer_middle VARCHAR (30),
Ccustomer_last VARCHAR (30),
customer_primary_phone VARCHAR(15) NOT NULL,
customer_secondary_phone VARCHAR(15)

);

CREATE TABLE ORDERS(

order_id serial PRIMARY KEY,
customer_id INT NOT NULL,
order_date DATE,
order_payment_type VARCHAR(15) NOT NULL,
order_receiving_type VARCHAR(15) NOT NULL,
order_receipt_number INT UNIQUE,
discount_rate NUMERIC (5,4),
FOREIGN KEY (customer_id) REFERENCES CUSTOMER(customer_id)

);

CREATE TABLE ORDER_DETAILS(

furniture_id INT NOT NULL,
order_id INT NOT NULL,
ordered_color VARCHAR(15) NOT NULL,
ordered_size VARCHAR(30) NOT NULL,
ordered_quantity INT NOT NULL,
PRIMARY KEY(furniture_id, order_id, ordered_color, ordered_size),
FOREIGN KEY (furniture_id) REFERENCES FURNITURE(furniture_id),
FOREIGN KEY (order_id) REFERENCES ORDERS(order_id)

);

CREATE TABLE INSTALLMENT(

installment_id SERIAL PRIMARY KEY,
total_installments INT NOT NULL,
down_payment INT NOT NULL,
installment_payment_status VARCHAR(10)NOT NULL,
final_date_due DATE NOT NULL

);

CREATE TABLE INSTALLMENT_PAYMENT(

installment_id INT NOT NULL,
installment_payment_number INT,
FOREIGN KEY (installment_id) REFERENCES INSTALLMENT(installment_id),
PRIMARY KEY (installment_id, installment_payment_number)

);

CREATE TABLE DELIVERY_ORDER(   

delivery_id SERIAL PRIMARY KEY,    
order_id INT NOT NULL,
FOREIGN KEY (order_id) REFERENCES ORDERS(order_id)

);

CREATE TABLE EMPLOYEE(

employee_id SERIAL PRIMARY KEY,
employee_first_name name_type, 
employee_middle_name name_type,
employee_last_name name_type,
employee_city address_type,
employee_street address_type,
employee_building_No INT,
employee_email_address VARCHAR (50) NOT NULL,
employee_birth_date DATE,
employee_hire_date DATE NOT NULL,
employee_phone phone_type,
employee_worked_hours INT NOT NULL,
employee_hourly_rate INT NOT NULL

);

CREATE TABLE DELIVERY_STAFF(      

delivery_staff_role VARCHAR (30) NOT NULL,
employee_id INT NOT NULL,
delivery_van_license VARCHAR (30) NOT NULL,
FOREIGN KEY (employee_id) REFERENCES EMPLOYEE(employee_id),
PRIMARY KEY(employee_id,delivery_staff_role)

);

CREATE TABLE DELIVERY(      

delivery_id INT NOT NULL,
employee_id INT NOT NULL,
delivery_date DATE,
delivery_city address_type NOT NULL,            
delivery_street address_type NOT NULL,
delivery_building_No INT NOT NULL,
delivery_floor_No INT NOT NULL,
delivery_status VARCHAR (10) NOT NULL,
FOREIGN KEY (employee_id) REFERENCES EMPLOYEE(employee_id),
FOREIGN KEY (delivery_id) REFERENCES DELIVERY_ORDER(delivery_id),
PRIMARY KEY (delivery_id, employee_id)

);

CREATE TABLE WAREHOUSE_KEEPER(      

warehouse_keeper_number SERIAL NOT NULL,
employee_id INT NOT NULL,
FOREIGN KEY(employee_id) REFERENCES EMPLOYEE(employee_id),
PRIMARY KEY(warehouse_keeper_number)

);

CREATE TABLE SALES_ASSISTANT(      

sales_assistant_section VARCHAR(30) NOT NULL,
employee_id INT NOT NULL,
FOREIGN KEY(employee_id) REFERENCES EMPLOYEE(employee_id),
PRIMARY KEY(employee_id,sales_assistant_section)

);

CREATE TABLE ACCOUNTANT(      

accountant_role VARCHAR(30) NOT NULL,
employee_id INT NOT NULL,
FOREIGN KEY(employee_id) REFERENCES EMPLOYEE(employee_id),
PRIMARY KEY(employee_id,accountant_role)

);

CREATE TABLE MANAGER(      

manager_number SERIAL NOT NULL,
manager_office_number INT NOT NULL,
employee_id INT NOT NULL,
FOREIGN KEY(employee_id) REFERENCES EMPLOYEE(employee_id),
PRIMARY KEY(manager_number)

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
ALTER TABLE FURNITURE ALTER COLUMN furniture_color TYPE color_type;
ALTER TABLE FURNITURE ALTER COLUMN furniture_size TYPE size_type;
ALTER TABLE FURNITURE ADD CHECK((furniture_section = 'Bedroom' AND furniture_category IN ('Kids Bed', 'Adult Bed', 'Wardrobe', 'Nightstand'))
OR (furniture_section = 'Dining Room' AND furniture_category IN ('Dining Table', 'Dining Chairs', 'Dining Set', 'Kitchen Cabinet Set'))
OR (furniture_section = 'Living Room' AND furniture_category IN ('Sofa Set', 'Coffee Table')));
ALTER TABLE FURNITURE ADD CHECK ((furniture_category IN ('Kids Bed', 'Adult Bed') AND furniture_size IN('Single', 'Double', 'Queen', 'King'))
OR (furniture_category = 'Wardrobe' AND furniture_size IN ('2-Door', '3-Door', '4-Door'))
OR (furniture_category IN ('Sofa Set', 'Dining Set', 'Dining Table') AND furniture_size IN ('4-Seater', '6-Seater', '7-Seater', '8-Seater', 'L-Shape'))
OR (furniture_category IN ('Nightstand', 'Dining Chairs', 'Kitchen Cabinet Set', 'Coffee Table') AND furniture_size IN ('Small', 'Medium', 'Large', 'Standard'))); 
ALTER TABLE SUPPLYMENT RENAME COLUMN supplyment_color TO supplied_color;
ALTER TABLE SUPPLYMENT RENAME COLUMN supplyment_date TO supply_date;
ALTER TABLE SUPPLYMENT ALTER COLUMN supplied_color TYPE color_type;
ALTER TABLE SUPPLYMENT RENAME COLUMN supplyment_size TO supplied_size;
ALTER TABLE SUPPLYMENT ALTER COLUMN supplied_size TYPE size_type;
ALTER TABLE SUPPLYMENT RENAME COLUMN supplyment_quantity TO supplied_quantity;
ALTER TABLE SUPPLYMENT ALTER COLUMN supplied_quantity TYPE quantity_type USING supplied_quantity::quantity_type;
ALTER TABLE SUPPLYMENT ADD CHECK (supplied_quantity >= 0);
ALTER TABLE SUPPLYMENT ALTER COLUMN furniture_purchase_price TYPE NUMERIC(10, 2);
ALTER TABLE WAREHOUSE ALTER COLUMN warehouse_city TYPE address_type;
ALTER TABLE WAREHOUSE ALTER COLUMN warehouse_street TYPE address_type;
ALTER TABLE WAREHOUSE ALTER COLUMN warehouse_phone TYPE phone_type;
ALTER TABLE INVENTORY ALTER COLUMN inventory_color TYPE color_type;
ALTER TABLE INVENTORY ALTER COLUMN inventory_size TYPE size_type;
ALTER TABLE INVENTORY DROP COLUMN inventory_current_quantity;
ALTER TABLE CUSTOMER RENAME COLUMN customer_first TO customer_first_name;
ALTER TABLE CUSTOMER ALTER COLUMN customer_first_name TYPE name_type;
ALTER TABLE CUSTOMER RENAME COLUMN customer_middle TO customer_middle_name;
ALTER TABLE CUSTOMER ALTER COLUMN customer_middle_name TYPE name_type;
ALTER TABLE CUSTOMER RENAME COLUMN Ccustomer_last TO customer_last_name;
ALTER TABLE CUSTOMER ALTER COLUMN customer_last_name TYPE name_type;
ALTER TABLE CUSTOMER ALTER COLUMN customer_primary_phone TYPE phone_type;
ALTER TABLE ORDERS DROP COLUMN order_receipt_number;
ALTER TABLE ORDERS ALTER COLUMN discount_rate TYPE NUMERIC(10, 3);
ALTER TABLE ORDERS ADD CHECK (order_payment_type IN ('Cash', 'Installment'));
ALTER TABLE ORDERS ADD CHECK (order_receiving_type IN ('Pickup', 'Delivery'));
ALTER TABLE ORDER_DETAILS ALTER COLUMN ordered_color TYPE color_type;
ALTER TABLE ORDER_DETAILS ALTER COLUMN ordered_size TYPE size_type;
ALTER TABLE ORDER_DETAILS ALTER COLUMN ordered_quantity TYPE quantity_type;
ALTER TABLE INSTALLMENT ADD COLUMN order_id INT NOT NULL UNIQUE;
ALTER TABLE INSTALLMENT ADD FOREIGN KEY (order_id) REFERENCES ORDERS(order_id);
ALTER TABLE INSTALLMENT RENAME COLUMN installment_payment_status TO installment_status;
ALTER TABLE INSTALLMENT ADD CHECK (installment_status IN ('Active', 'Completed', 'Overdue'));
ALTER TABLE EMPLOYEE ALTER COLUMN employee_city DROP NOT NULL;
ALTER TABLE EMPLOYEE ALTER COLUMN employee_street DROP NOT NULL;
ALTER TABLE DELIVERY ADD CHECK (delivery_status IN ('Pending', 'On_Way', 'Delivered'));
ALTER TABLE DELIVERY_STAFF ADD CHECK (delivery_staff_role IN ('Driver', 'Helper'));
ALTER TABLE SALES_ASSISTANT ADD CHECK (sales_assistant_section IN ('Bedroom', 'Dining Room', 'Living Room'));
ALTER TABLE ACCOUNTANT ADD CHECK (accountant_role IN ('Customer Accountant', 'Supplyment Accountant'));
ALTER TABLE INVENTORY ALTER COLUMN inventory_selling_price TYPE NUMERIC(10, 2);
ALTER TABLE INSTALLMENT_PAYMENT ADD COLUMN payment_date DATE ;
ALTER TABLE EMPLOYEE ADD COLUMN username VARCHAR(30) UNIQUE;
ALTER TABLE EMPLOYEE ADD COLUMN password VARCHAR(50);
ALTER TABLE FURNITURE DROP COLUMN furniture_size;
ALTER TABLE FURNITURE DROP COLUMN furniture_color;
ALTER TABLE INVENTORY DROP CONSTRAINT IF EXISTS uq_inventory;
ALTER TABLE INVENTORY ADD CONSTRAINT uq_inventory UNIQUE (furniture_id, inventory_color, inventory_size);
ALTER TABLE FURNITURE ADD CONSTRAINT uq_furniture UNIQUE (furniture_category, furniture_section);
ALTER TABLE INVENTORY DROP CONSTRAINT IF EXISTS uq_inventory;--جديد اذا ما نفذتي سطر 284 ما تنفذي هاد 

--جديد:تريغر
CREATE OR REPLACE FUNCTION add_inventory_row() RETURNS trigger AS $$
BEGIN
  INSERT INTO INVENTORY (furniture_id, warehouse_id, inventory_color, inventory_size, inventory_selling_price)
  VALUES (NEW.furniture_id, 1, NEW.supplied_color, NEW.supplied_size, CEIL(NEW.furniture_purchase_price * 1.3))
  ON CONFLICT (furniture_id, inventory_color, inventory_size) DO NOTHING;
  RETURN NEW;
END; $$ LANGUAGE plpgsql;

DROP TRIGGER IF EXISTS trg_add_inventory ON SUPPLYMENT;
CREATE TRIGGER trg_add_inventory AFTER INSERT ON SUPPLYMENT
FOR EACH ROW EXECUTE FUNCTION add_inventory_row();
-- لهون التريغر 

--insert statements

-- SUPPLIER (5 rows)
INSERT INTO SUPPLIER VALUES (DEFAULT, 'The Modern House', '0522334455', 'modern.@gmail.com', 'Nablus', 'Al_Quds_Street', '500002211');
INSERT INTO SUPPLIER VALUES (DEFAULT, 'Al_Noor_Furniture', '0522334400', 'alnoor.@gmail.com', 'Hebron', 'Ebrahimi_street', '544442211');
INSERT INTO SUPPLIER VALUES (DEFAULT, 'Furniture_Kindom', '0577334455', 'fur_kind.@gmail.com', 'Nablus', 'Hai_Alzahrah', '500002200');
INSERT INTO SUPPLIER VALUES (DEFAULT, 'carpentry_workshop', '0598334455', 'carpentry.@gmail.com', 'Jenin', 'Al_Aqsa_Street', '330002211');
INSERT INTO SUPPLIER VALUES (DEFAULT, 'woodshop', '0598377755', 'woodshop.@gmail.com', 'Qalqilya', 'City_Center_street', '440002211');

-- FURNITURE (5 rows)
INSERT INTO FURNITURE VALUES (DEFAULT, 'Kids Bed', 'Bedroom');
INSERT INTO FURNITURE VALUES (DEFAULT, 'Coffee Table', 'Living Room');
INSERT INTO FURNITURE VALUES (DEFAULT, 'Sofa Set', 'Living Room');
INSERT INTO FURNITURE VALUES (DEFAULT, 'Wardrobe', 'Bedroom');
INSERT INTO FURNITURE VALUES (DEFAULT, 'Dining Set', 'Dining Room');

-- SUPPLYMENT (5 rows)
INSERT INTO SUPPLYMENT VALUES (DEFAULT, 1, 1, '2026-02-08', '2026-02-15', 'brown', 'Single',   50, 10000.00);
INSERT INTO SUPPLYMENT VALUES (DEFAULT, 2, 2, '2026-02-18', '2026-02-20', 'black', 'Medium',  10,  7000.00);
INSERT INTO SUPPLYMENT VALUES (DEFAULT, 2, 3, '2026-03-03', '2026-03-15', 'brown', '7-Seater', 22,  8500.00);
INSERT INTO SUPPLYMENT VALUES (DEFAULT, 4, 4, '2026-07-17', '2026-08-15', 'white', '3-Door',   35,  3000.00);
INSERT INTO SUPPLYMENT VALUES (DEFAULT, 3, 5, '2026-08-08', '2026-09-20', 'white', '6-Seater', 10, 25000.00);

-- WAREHOUSE (5 rows)
INSERT INTO WAREHOUSE VALUES (DEFAULT, 'Nablus', 'Al_aqsa', 5, '0568888888');
INSERT INTO WAREHOUSE VALUES (DEFAULT, 'Jenin', 'Al_zaitoona', 11, '0568888888');
INSERT INTO WAREHOUSE VALUES (DEFAULT, 'Hebron', 'Al_quds', 4, '0568888888');
INSERT INTO WAREHOUSE VALUES (DEFAULT, 'Nablus', 'Al_hayah', 5, '0568888888');
INSERT INTO WAREHOUSE VALUES (DEFAULT, 'Ramallah', 'Al_zahrah', 17, '0568888888');

-- INVENTORY (5 rows)
--جديد
--بدنا نعملهم ديليت لانه خلص مع التريغر لما يصير سبلايمنت بصير عندي صفوف انفينتوري
--INSERT INTO INVENTORY VALUES (DEFAULT, 1, 1, 'brown', 'Single', 13000);
--INSERT INTO INVENTORY VALUES (DEFAULT, 2, 2, 'black', 'Medium', 9500);
--INSERT INTO INVENTORY VALUES (DEFAULT, 3, 1, 'brown', '7-Seater', 11000);
--INSERT INTO INVENTORY VALUES (DEFAULT, 4, 3, 'white', '3-Door', 4500);
--INSERT INTO INVENTORY VALUES (DEFAULT, 5, 4, 'white', '6-Seater', 30000);
delete from INVENTORY;-- عشان الحذف

-- CUSTOMER (5 rows)
INSERT INTO CUSTOMER VALUES (DEFAULT, 'Ahmad', 'Mohammad', 'Saleh', '0599112233', '0569112233');
INSERT INTO CUSTOMER VALUES (DEFAULT, 'Lina', 'Tariq', 'Mansour', '0599223344', NULL);
INSERT INTO CUSTOMER VALUES (DEFAULT, 'Yousef', 'Ibrahim', 'Haddad', '0599334455', '0529334455');
INSERT INTO CUSTOMER VALUES (DEFAULT, 'Noor', 'Khaled', 'Qasem', '0599445566', NULL);
INSERT INTO CUSTOMER VALUES (DEFAULT, 'Omar', 'Samir', 'Darwish', '0599556677', '0569556677');

-- ORDERS (5 rows)
INSERT INTO ORDERS VALUES (DEFAULT, 1, '2026-03-01', 'Installment', 'Delivery', 1001, 0.050);
INSERT INTO ORDERS VALUES (DEFAULT, 2, '2026-03-05', 'Cash', 'Pickup', 1002, 0.000);
INSERT INTO ORDERS VALUES (DEFAULT, 3, '2026-03-10', 'Installment', 'Delivery', 1003, 0.100);
INSERT INTO ORDERS VALUES (DEFAULT, 4, '2026-03-14', 'Cash', 'Delivery', 1004, 0.025);
INSERT INTO ORDERS VALUES (DEFAULT, 5, '2026-03-20', 'Installment', 'Pickup', 1005, 0.000);

-- ORDER_DETAILS (5 rows)
INSERT INTO ORDER_DETAILS VALUES (1, 1, 'brown', 'Single', 1);
INSERT INTO ORDER_DETAILS VALUES (2, 2, 'black', 'Medium', 2);
INSERT INTO ORDER_DETAILS VALUES (3, 3, 'brown', '7-Seater', 1);
INSERT INTO ORDER_DETAILS VALUES (4, 4, 'white', '3-Door', 4);
INSERT INTO ORDER_DETAILS VALUES (5, 5, 'white', '6-Seater', 1);

-- INSTALLMENT (5 rows)
INSERT INTO INSTALLMENT VALUES (DEFAULT, 6, 3000, 'Active', '2026-09-01', 1);
INSERT INTO INSTALLMENT VALUES (DEFAULT, 12, 4000, 'Active', '2027-03-10', 3);
INSERT INTO INSTALLMENT VALUES (DEFAULT, 4, 10000, 'Completed', '2026-07-20', 5);
INSERT INTO INSTALLMENT VALUES (DEFAULT, 3, 2000, 'Active', '2026-06-15', 2);
INSERT INTO INSTALLMENT VALUES (DEFAULT, 8, 5000, 'Overdue', '2026-11-01', 4);

-- INSTALLMENT_PAYMENT (5 rows)
INSERT INTO INSTALLMENT_PAYMENT VALUES (1, 1 ,'2026-09-01');
INSERT INTO INSTALLMENT_PAYMENT VALUES (1, 2 ,'2026-09-02');
INSERT INTO INSTALLMENT_PAYMENT VALUES (2, 1 ,'2026-09-03');
INSERT INTO INSTALLMENT_PAYMENT VALUES (3, 1 ,'2026-09-04');
INSERT INTO INSTALLMENT_PAYMENT VALUES (4, 1 ,'2026-09-05');

-- DELIVERY_ORDER (5 rows)
INSERT INTO DELIVERY_ORDER VALUES (DEFAULT, 1);
INSERT INTO DELIVERY_ORDER VALUES (DEFAULT, 2);
INSERT INTO DELIVERY_ORDER VALUES (DEFAULT, 3);
INSERT INTO DELIVERY_ORDER VALUES (DEFAULT, 4);
INSERT INTO DELIVERY_ORDER VALUES (DEFAULT, 5);

-- EMPLOYEE (5 rows)
INSERT INTO EMPLOYEE VALUES (DEFAULT, 'Tariq', 'Ali', 'Nassar', 'Nablus', 'Rafidia', 10, 'tariq.nassar@showroom.com', '1992-04-12', '2023-01-15', '0598101010', 160, 25);
INSERT INTO EMPLOYEE VALUES (DEFAULT, 'Dana', 'Hasan', 'Odeh', 'Nablus', 'Al_Makhfieh', 4, 'dana.odeh@showroom.com', '1995-08-22', '2024-02-01', '0598202020', 150, 22);
INSERT INTO EMPLOYEE VALUES (DEFAULT, 'Samir', 'Fadi', 'Khoury', 'Ramallah', 'Al_Tireh', 8, 'samir.khoury@showroom.com', '1989-11-05', '2022-06-10', '0598303030', 170, 30);
INSERT INTO EMPLOYEE VALUES (DEFAULT, 'Rania', 'Zaid', 'Bitar', 'Jenin', 'Nazareth_St', 19, 'rania.bitar@showroom.com', '1997-01-30', '2025-01-20', '0598404040', 140, 20);
INSERT INTO EMPLOYEE VALUES (DEFAULT, 'Mahmoud', 'Sami', 'Jaber', 'Hebron', 'Ein_Sara', 3, 'mahmoud.jaber@showroom.com', '1991-07-18', '2023-09-01', '0598505050', 165, 24);
UPDATE EMPLOYEE SET username = 'sales', password = '1234' WHERE employee_id = 1;
UPDATE EMPLOYEE SET username = 'purchasing', password = '1234' WHERE employee_id = 2;
UPDATE EMPLOYEE SET username = 'manager', password = '1234' WHERE employee_id = 3;


-- DELIVERY_STAFF (5 rows)
INSERT INTO DELIVERY_STAFF VALUES ('Driver', 1, 'VAN-101');
INSERT INTO DELIVERY_STAFF VALUES ('Driver', 2, 'VAN-102');
INSERT INTO DELIVERY_STAFF VALUES ('Helper', 3, 'VAN-101');
INSERT INTO DELIVERY_STAFF VALUES ('Driver', 4, 'VAN-103');
INSERT INTO DELIVERY_STAFF VALUES ('Helper', 5, 'VAN-102');

-- DELIVERY (5 rows)
INSERT INTO DELIVERY VALUES (1, 1, '2026-03-03', 'Nablus', 'Al_Quds', 12, 2, 'Delivered');
INSERT INTO DELIVERY VALUES (2, 2, '2026-03-06', 'Nablus', 'Al_Salam', 7, 1, 'Delivered');
INSERT INTO DELIVERY VALUES (3, 1, '2026-03-12', 'Ramallah', 'Rukab', 21, 4, 'On_Way');
INSERT INTO DELIVERY VALUES (4, 4, '2026-03-15', 'Jenin', 'Cinema_St', 9, 3, 'Pending');
INSERT INTO DELIVERY VALUES (5, 2, '2026-03-22', 'Hebron', 'Al_Shuhada', 15, 2, 'Pending');

-- WAREHOUSE_KEEPER (5 rows)
INSERT INTO WAREHOUSE_KEEPER VALUES (DEFAULT, 1);
INSERT INTO WAREHOUSE_KEEPER VALUES (DEFAULT, 2);
INSERT INTO WAREHOUSE_KEEPER VALUES (DEFAULT, 3);
INSERT INTO WAREHOUSE_KEEPER VALUES (DEFAULT, 4);
INSERT INTO WAREHOUSE_KEEPER VALUES (DEFAULT, 5);

-- SALES_ASSISTANT (5 rows)
INSERT INTO SALES_ASSISTANT VALUES ('Bedroom', 1);
INSERT INTO SALES_ASSISTANT VALUES ('Living Room', 2);
INSERT INTO SALES_ASSISTANT VALUES ('Dining Room', 3);
INSERT INTO SALES_ASSISTANT VALUES ('Bedroom', 4);
INSERT INTO SALES_ASSISTANT VALUES ('Living Room', 5);

-- ACCOUNTANT (5 rows)
INSERT INTO ACCOUNTANT VALUES ('Customer Accountant', 1);
INSERT INTO ACCOUNTANT VALUES ('Supplyment Accountant', 2);
INSERT INTO ACCOUNTANT VALUES ('Customer Accountant', 3);
INSERT INTO ACCOUNTANT VALUES ('Supplyment Accountant', 4);
INSERT INTO ACCOUNTANT VALUES ('Customer Accountant', 5);

-- MANAGER (5 rows)
INSERT INTO MANAGER VALUES (DEFAULT, 101, 1);
INSERT INTO MANAGER VALUES (DEFAULT, 102, 2);
INSERT INTO MANAGER VALUES (DEFAULT, 103, 3);
INSERT INTO MANAGER VALUES (DEFAULT, 104, 4);
INSERT INTO MANAGER VALUES (DEFAULT, 105, 5);

-- 12/17/2026جديد
ALTER TABLE FURNITURE DROP CONSTRAINT IF EXISTS furniture_check;
ALTER TABLE FURNITURE ADD CONSTRAINT furniture_check CHECK (
    (furniture_section = 'Bedroom' AND furniture_category IN ('Kids Bed', 'Adult Bed', 'Wardrobe', 'NightStand'))
    OR (furniture_section = 'Dining Room' AND furniture_category IN ('Dining Table', 'Dining Chairs', 'Dining Set', 'Kitchen Cabinet Set'))
    OR (furniture_section = 'Living Room' AND furniture_category IN ('Sofa Set', 'Coffee Table'))
);

ALTER TABLE FURNITURE DROP CONSTRAINT IF EXISTS furniture_check1;

ALTER TABLE FURNITURE ALTER COLUMN furniture_category TYPE VARCHAR(30);

INSERT INTO FURNITURE VALUES (DEFAULT, 'Adult Bed', 'Bedroom');
INSERT INTO FURNITURE VALUES (DEFAULT, 'Dining Table', 'Dining Room');
INSERT INTO FURNITURE VALUES (DEFAULT, 'NightStand', 'Bedroom');
INSERT INTO FURNITURE VALUES (DEFAULT, 'Dining Chairs', 'Dining Room');
INSERT INTO FURNITURE VALUES (DEFAULT, 'Kitchen Cabinet Set', 'Dining Room');
--لهون

--جديد 12/18/2026

DELETE FROM ORDER_DETAILS;
DELETE FROM SUPPLYMENT;
DELETE FROM INVENTORY;

-- إذا العمود موجود من المحاولة السابقة، بتتجاهل
ALTER TABLE SUPPLYMENT ADD COLUMN IF NOT EXISTS warehouse_id INT REFERENCES WAREHOUSE(warehouse_id);
ALTER TABLE ORDER_DETAILS ADD COLUMN IF NOT EXISTS warehouse_id INT REFERENCES WAREHOUSE(warehouse_id);

ALTER TABLE SUPPLYMENT ALTER COLUMN warehouse_id SET NOT NULL;
ALTER TABLE ORDER_DETAILS ALTER COLUMN warehouse_id SET NOT NULL;

ALTER TABLE INVENTORY DROP CONSTRAINT IF EXISTS uq_inventory;
ALTER TABLE INVENTORY ADD CONSTRAINT uq_inventory UNIQUE (furniture_id, warehouse_id, inventory_color, inventory_size);

-- 5) التريغر (يستخدم مخزن السبلايمنت)
CREATE OR REPLACE FUNCTION add_inventory_row() RETURNS trigger AS $$
BEGIN
  INSERT INTO INVENTORY (furniture_id, warehouse_id, inventory_color, inventory_size, inventory_selling_price)
  VALUES (NEW.furniture_id, NEW.warehouse_id, NEW.supplied_color, NEW.supplied_size, CEIL(NEW.furniture_purchase_price * 1.3))
  ON CONFLICT (furniture_id, warehouse_id, inventory_color, inventory_size) DO NOTHING;
  RETURN NEW;
END; $$ LANGUAGE plpgsql;

DROP TRIGGER IF EXISTS trg_add_inventory ON SUPPLYMENT;
CREATE TRIGGER trg_add_inventory AFTER INSERT ON SUPPLYMENT
FOR EACH ROW EXECUTE FUNCTION add_inventory_row();

-- (ثم الـ ALTERs والتريغر)

INSERT INTO SUPPLYMENT (supplier_id, furniture_id, warehouse_id, request_date, supply_date, supplied_color, supplied_size, supplied_quantity, furniture_purchase_price) VALUES
(1, 1, 1, '2026-02-08', '2026-02-15', 'brown', 'Single',   50, 10000.00),
(1, 1, 2, '2026-02-10', '2026-02-18', 'brown', 'Single',   20, 10200.00),
(2, 2, 2, '2026-02-18', '2026-02-20', 'black', 'Medium',   10,  7000.00),
(2, 3, 1, '2026-03-03', '2026-03-15', 'brown', '7-Seater', 22,  8500.00),
(4, 4, 3, '2026-07-17', '2026-08-15', 'white', '3-Door',   35,  3000.00),
(3, 5, 4, '2026-08-08', '2026-09-20', 'white', '6-Seater', 10, 25000.00);

-- بعدها الأوردر ديتيلز (بعد ما صار الإنفنتوري)
INSERT INTO ORDER_DETAILS (furniture_id, order_id, ordered_color, ordered_size, ordered_quantity, warehouse_id) VALUES
(1, 1, 'brown', 'Single',   1, 1),
(2, 2, 'black', 'Medium',   2, 2),
(3, 3, 'brown', '7-Seater', 1, 1),
(4, 4, 'white', '3-Door',   4, 3),
(5, 5, 'white', '6-Seater', 1, 4);

--لهون

--جديد 12/18/2026
UPDATE WAREHOUSE SET warehouse_phone = '0568888881' WHERE warehouse_id = 1;
UPDATE WAREHOUSE SET warehouse_phone = '0568888882' WHERE warehouse_id = 2;
UPDATE WAREHOUSE SET warehouse_phone = '0568888883' WHERE warehouse_id = 3;
UPDATE WAREHOUSE SET warehouse_phone = '0568888884' WHERE warehouse_id = 4;
UPDATE WAREHOUSE SET warehouse_phone = '0568888885' WHERE warehouse_id = 5;

ALTER TABLE SUPPLIER  ADD CONSTRAINT uq_supplier_phone  UNIQUE (supplier_phone);
ALTER TABLE WAREHOUSE ADD CONSTRAINT uq_warehouse_phone UNIQUE (warehouse_phone);
--لهون

--جديد 12/18/2026
DROP TRIGGER IF EXISTS trg_add_inventory ON SUPPLYMENT;
CREATE TRIGGER trg_add_inventory AFTER INSERT OR UPDATE ON SUPPLYMENT
FOR EACH ROW EXECUTE FUNCTION add_inventory_row();
--لهون

--جديد 12/19/2026
TRUNCATE INVENTORY RESTART IDENTITY;
UPDATE SUPPLYMENT SET supplied_color = supplied_color;
--لهون

--12/18/2026 جديد

TRUNCATE EMPLOYEE RESTART IDENTITY CASCADE;

-- EMPLOYEE (10 rows)
INSERT INTO EMPLOYEE (employee_first_name, employee_middle_name, employee_last_name, employee_city, employee_street,
    employee_building_No, employee_email_address, employee_birth_date, employee_hire_date, employee_phone,
    employee_worked_hours, employee_hourly_rate, username, password) VALUES
('Layla',  'Ahmad',  'Hamdan',  'Nablus',   'Al_Quds_Street',  12, 'layla.h@showroom.com',  '1995-03-14', '2022-01-10', '0591111101', 176, 25, 'sales',      '1234'),
('Omar',   'Khaled', 'Saleh',   'Nablus',   'Rafidia',          7, 'omar.s@showroom.com',   '1992-07-21', '2021-05-03', '0591111102', 180, 26, 'purchasing', '1234'),
('Huda',   'Yousef', 'Nasser',  'Ramallah', 'Al_Irsal',         3, 'huda.n@showroom.com',   '1988-11-02', '2019-09-01', '0591111103', 160, 40, 'manager',    '1234'),
('Samer',  'Ali',    'Qasem',   'Jenin',    'Al_Aqsa_Street',   9, 'samer.q@showroom.com',  '1996-01-30', '2023-02-15', '0591111104', 190, 20, NULL, NULL),
('Tareq',  'Omar',   'Zaid',    'Hebron',   'Ein_Sara',        15, 'tareq.z@showroom.com',  '1994-05-18', '2022-08-22', '0591111105', 185, 20, NULL, NULL),
('Yazan',  'Majed',  'Odeh',    'Nablus',   'Al_Maajeen',       4, 'yazan.o@showroom.com',  '1999-09-09', '2024-03-01', '0591111106', 170, 18, NULL, NULL),
('Khaled', 'Nabil',  'Haddad',  'Hebron',   'Al_Salam',        21, 'khaled.h@showroom.com', '1990-12-25', '2020-06-12', '0591111107', 176, 22, NULL, NULL),
('Rami',   'Fadi',   'Mansour', 'Ramallah', 'Al_Masyoun',       6, 'rami.m@showroom.com',   '1993-04-04', '2021-11-30', '0591111108', 176, 22, NULL, NULL),
('Dana',   'Sami',   'Barakat', 'Nablus',   'Al_Hayah',         8, 'dana.b@showroom.com',   '1997-08-16', '2023-07-05', '0591111109', 168, 23, NULL, NULL),
('Nour',   'Adel',   'Khalil',  'Jenin',    'Al_Zaitoona',     14, 'nour.k@showroom.com',   '1998-02-27', '2024-01-20', '0591111110', 168, 23, NULL, NULL);

-- ACCOUNTANT (employees 1, 2)
INSERT INTO ACCOUNTANT (accountant_role, employee_id) VALUES ('Customer Accountant', 1);
INSERT INTO ACCOUNTANT (accountant_role, employee_id) VALUES ('Supplyment Accountant', 2);

-- MANAGER (employee 3)
INSERT INTO MANAGER (manager_office_number, employee_id) VALUES (101, 3);

-- DELIVERY_STAFF (employees 4, 5, 6)
INSERT INTO DELIVERY_STAFF (delivery_staff_role, employee_id, delivery_van_license) VALUES ('Driver', 4, 'VAN-1001');
INSERT INTO DELIVERY_STAFF (delivery_staff_role, employee_id, delivery_van_license) VALUES ('Driver', 5, 'VAN-1002');
INSERT INTO DELIVERY_STAFF (delivery_staff_role, employee_id, delivery_van_license) VALUES ('Helper', 6, 'VAN-1003');

-- DELIVERY (5 rows)
INSERT INTO DELIVERY VALUES (1, 4, '2026-03-03', 'Nablus', 'Al_Quds', 12, 2, 'Delivered');
INSERT INTO DELIVERY VALUES (2, 5, '2026-03-06', 'Nablus', 'Al_Salam', 7, 1, 'Delivered');
INSERT INTO DELIVERY VALUES (3, 4, '2026-03-12', 'Ramallah', 'Rukab', 21, 4, 'On_Way');
INSERT INTO DELIVERY VALUES (4, 6, '2026-03-15', 'Jenin', 'Cinema_St', 9, 3, 'Pending');
INSERT INTO DELIVERY VALUES (5, 5, '2026-03-22', 'Hebron', 'Al_Shuhada', 15, 2, 'Pending');

-- WAREHOUSE_KEEPER (employees 7, 8)
INSERT INTO WAREHOUSE_KEEPER (employee_id) VALUES (7);
INSERT INTO WAREHOUSE_KEEPER (employee_id) VALUES (8);

-- SALES_ASSISTANT (employees 9, 10)
INSERT INTO SALES_ASSISTANT (sales_assistant_section, employee_id) VALUES ('Bedroom', 9);
INSERT INTO SALES_ASSISTANT (sales_assistant_section, employee_id) VALUES ('Living Room', 10);

--لهون
-- new mona
TRUNCATE TABLE supplyment RESTART IDENTITY CASCADE;

INSERT INTO SUPPLYMENT (supplier_id, furniture_id, warehouse_id, request_date, supply_date, supplied_color, supplied_size, supplied_quantity, furniture_purchase_price) VALUES
(1, 1, 1, '2026-02-08', '2026-02-15', 'brown', 'Single',   50, 10000.00),
(1, 1, 2, '2026-02-10', '2026-02-18', 'brown', 'Single',   20, 10200.00),
(2, 2, 2, '2026-02-18', '2026-02-20', 'black', 'Medium',   10,  7000.00),
(2, 3, 1, '2026-03-03', '2026-03-15', 'brown', '7-Seater', 22,  8500.00),
(4, 4, 3, '2026-07-17', '2026-08-15', 'white', '3-Door',   35,  3000.00),
(3, 5, 4, '2026-08-08', '2026-09-20', 'white', '6-Seater', 10, 25000.00);
--لهون


