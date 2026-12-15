-- 1. users (password hashes are fake bcrypt-style placeholders)
INSERT INTO users (userid, username, email, passwordhash, first_name, last_name) VALUES
(1, 'amy.jones',   'amy.jones@example.com',   '$2a$10$testhash', 'Amy',   'Jones'),
(2, 'raj.patel',   'raj.patel@example.com',   '$2a$10$testhash', 'Raj',   'Patel'),
(3, 'sophie.l',    'sophie.l@example.com',    '$2a$10$testhash', 'Sophie', 'Lang'),
(4, 'tom.baker',   'tom.baker@example.com',   '$2a$10$testhash', 'Tom',    'Baker'),
(5, 'nadia.k',     'nadia.k@example.com',     '$2a$10$testhash', 'Nadia',  'Khan'),
(6, 'guest.user',  'guest@example.com',       '$2a$10$testhash', NULL,     NULL);

-- 2. product_type
INSERT INTO product_type (typeid, product_type_name) VALUES
(1, 'T-Shirts'),
(2, 'Jeans'),
(3, 'Shoes'),
(4, 'Jackets'),
(5, 'Accessories');

-- 3. product
INSERT INTO product (productid, typeid, product_name) VALUES
(1, 1, 'Classic Cotton Tee'),
(2, 1, 'Graphic Print Tee'),
(3, 2, 'Slim Fit Jeans'),
(4, 2, 'Relaxed Fit Jeans'),
(5, 3, 'Running Trainers'),
(6, 3, 'Leather Boots'),
(7, 4, 'Waterproof Parka'),
(8, 5, 'Canvas Backpack');

-- 4. item (a product in a specific size/colour)
INSERT INTO item (itemid, productid, item_size, item_colour, item_picture, item_price) VALUES
(1,  1, 'S',  'White', 'images/tee-white-s.jpg',   9.99),
(2,  1, 'M',  'White', 'images/tee-white-m.jpg',   9.99),
(3,  1, 'L',  'Black', 'images/tee-black-l.jpg',   9.99),
(4,  2, 'M',  'Navy',  'images/graphic-navy-m.jpg', 14.99),
(5,  3, '32', 'Blue',  'images/slim-blue-32.jpg',  39.99),
(6,  3, '34', 'Black', 'images/slim-black-34.jpg', 39.99),
(7,  4, '32', 'Blue',  NULL,                       44.50),
(8,  5, '9',  'Grey',  'images/trainers-grey-9.jpg', 64.95),
(9,  5, '10', 'Black', 'images/trainers-black-10.jpg', 64.95),
(10, 6, '9',  'Brown', 'images/boots-brown-9.jpg', 89.00),
(11, 7, 'M',  'Green', 'images/parka-green-m.jpg', 119.99),
(12, 8, '1', NULL, 'images/backpack.jpg',   29.99);

-- 5. inventory
INSERT INTO inventory (inventoryid, itemid, quantity, updatedat) VALUES
(1,  1, 50, '2026-12-01 09:00:00'),
(2,  2, 75, '2026-12-01 09:00:00'),
(3,  3, 40, '2026-12-01 09:00:00'),
(4,  4, 25, '2026-12-02 10:30:00'),
(5,  5, 30, '2026-12-02 10:30:00'),
(6,  6, 12, '2026-12-02 10:30:00'),
(7,  7, 18, '2026-12-03 08:15:00'),
(8,  8, 22, '2026-12-03 08:15:00'),
(9,  9,  0, '2026-12-03 08:15:00'),   -- out of stock, handy for testing
(10, 10, 8, '2026-12-04 14:00:00'),
(11, 11, 5, '2026-12-04 14:00:00'),
(12, 12, 60, '2026-12-04 14:00:00');

-- 6. cart
INSERT INTO cart (cartid, customerid, createdat) VALUES
(1, 1, '2026-12-10 18:20:00'),
(2, 2, '2026-12-11 12:05:00'),
(3, 3, '2026-12-12 20:45:00'),
(4, 4, '2026-12-13 09:30:00');

-- 7. cart_item
INSERT INTO cart_item (cartitemid, cartid, itemid, quantity) VALUES
(1, 1, 2,  2),
(2, 1, 8,  1),
(3, 2, 11, 1),
(4, 3, 5,  1),
(5, 3, 12, 1),
(6, 4, 4,  3);

-- 8. sales_order
INSERT INTO sales_order (orderid, customerid, ordernumber, timeorderplaced) VALUES
(1, 1, 100001, '2026-11-20 14:10:00'),
(2, 2, 100002, '2026-11-25 19:45:00'),
(3, 3, 100003, '2026-12-01 11:00:00'),
(4, 5, 100004, '2026-12-05 16:30:00'),
(5, 1, 100005, '2026-12-08 08:50:00');

-- 9. order_item (unitprice = price at time of purchase; discount is a £ amount per line)
INSERT INTO order_item (orderitemid, itemid, orderid, quantity, discount, unitprice) VALUES
(1,  1, 1, 2, 0.00,  9.99),
(2,  9, 1, 1, 5.00, 64.95),
(3,  11, 2, 1, 0.00, 119.99),
(4,  5, 3, 1, 0.00, 39.99),
(5,  12, 3, 2, NULL, 29.99),
(6,  10, 4, 1, 10.00, 89.00),
(7,  3, 5, 3, 0.00,  9.99),
(8,  7, 5, 1, 0.00, 44.50);

-- 10. payment (amount = sum(qty * unitprice - discount) per order)
INSERT INTO payment (paymentid, orderid, amount, paymentstatus, transactionreference) VALUES
(1, 1, 79.93,  'COMPLETED', 'TXN-20261120-0001'),
(2, 2, 119.99, 'COMPLETED', 'TXN-20261125-0002'),
(3, 3, 99.97,  'COMPLETED', 'TXN-20261201-0003'),
(4, 4, 79.00,  'PENDING',   'TXN-20261205-0004'),
(5, 5, 74.47,  'FAILED',    NULL);

SELECT 'users' AS tbl, COUNT(*) FROM users
UNION ALL SELECT 'product_type', COUNT(*) FROM product_type
UNION ALL SELECT 'product', COUNT(*) FROM product
UNION ALL SELECT 'item', COUNT(*) FROM item
UNION ALL SELECT 'inventory', COUNT(*) FROM inventory
UNION ALL SELECT 'cart', COUNT(*) FROM cart
UNION ALL SELECT 'cart_item', COUNT(*) FROM cart_item
UNION ALL SELECT 'sales_order', COUNT(*) FROM sales_order
UNION ALL SELECT 'order_item', COUNT(*) FROM order_item
UNION ALL SELECT 'payment', COUNT(*) FROM payment;
