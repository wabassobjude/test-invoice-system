INSERT INTO addresses (street, city, state, zip_code, country) VALUES ('Avenu Hamadou Hahidjo', 'Douala', 'Littoral', '123', 'Cameroun');
INSERT INTO addresses (street, city, state, zip_code, country) VALUES ('Bastos', 'Yaounde', 'Centre', '456', 'Cameroun');
INSERT INTO addresses (street, city, state, zip_code, country) VALUES ('Etoug-ebe', 'Yaounde', 'Centre', '789', 'Cameroun');
INSERT INTO addresses (street, city, state, zip_code, country) VALUES ('Koume', 'Bertoua', 'Est', '012', 'Cameroun');
INSERT INTO addresses (street, city, state, zip_code, country) VALUES ('Eetak', 'Yaounde', 'Centre', '345', 'Cameroun');

INSERT INTO customers (name, email, phone, address_id) VALUES ('Betsaleel', 'contact@betsaleel.com', '655349200', 1);
INSERT INTO customers (name, email, phone, address_id) VALUES ('John', 'john@gmail.com', '655340091', 2);
INSERT INTO customers (name, email, phone, address_id) VALUES ('Doe', 'doe@gmail.com', '656348201', 3);
INSERT INTO customers (name, email, phone, address_id) VALUES ('Saran', 'beh@gmail.com', '655340092', 4);
INSERT INTO customers (name, email, phone, address_id) VALUES ('psu-yde', 'psu@gmail.com', '698781200', 5);

INSERT INTO invoices (invoice_number, billing_address_id, customer_id) VALUES ('12345', 1, 1);

