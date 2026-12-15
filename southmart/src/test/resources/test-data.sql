-- ==========================================
-- 1. PRODUCT TYPES
-- ==========================================

INSERT INTO product_type (typeID, product_type_name)
VALUES
    (1, 'Clothing'),
    (2, 'Footwear'),
    (3, 'Accessories');


-- ==========================================
-- 2. USERS
-- ==========================================

INSERT INTO users
(userID, username, email, passwordHash, first_name, last_name)
VALUES
    (1, 'chantelle_test', 'chantelle@example.com', 'test_hash_001', 'Chantelle', 'Smith'),
    (2, 'james_test', 'james@example.com', 'test_hash_002', 'James', 'Brown'),
    (3, 'sophie_test', 'sophie@example.com', 'test_hash_003', 'Sophie', 'Taylor');


-- ==========================================
-- 3. PRODUCTS
-- ==========================================

INSERT INTO product (productID, typeID, product_name)
VALUES
    (1, 1, 'Oversized Hoodie'),
    (2, 1, 'Basic T-Shirt'),
    (3, 2, 'Running Trainers'),
    (4, 3, 'Leather Backpack');


-- ==========================================
-- 4. ITEMS
-- ==========================================

INSERT INTO item
(itemID, productID, item_size, item_colour, item_picture, item_price)
VALUES
    (1, 1, 'S', 'Black', 'hoodie_black.jpg', 35.99),
    (2, 1, 'M', 'Black', 'hoodie_black.jpg', 35.99),
    (3, 1, 'L', 'Grey', 'hoodie_grey.jpg', 35.99),
    (4, 2, 'M', 'White', 'tshirt_white.jpg', 15.99),
    (5, 3, '9', 'White', 'trainers_white.jpg', 65.00),
    (6, 4, 'One', 'Brown', 'backpack_brown.jpg', 49.99);


-- ==========================================
-- 5. INVENTORY
-- ==========================================

INSERT INTO inventory
(inventoryID, itemID, quantity, updatedAt)
VALUES
    (1, 1, 20, CURRENT_TIMESTAMP),
    (2, 2, 15, CURRENT_TIMESTAMP),
    (3, 3, 10, CURRENT_TIMESTAMP),
    (4, 4, 30, CURRENT_TIMESTAMP),
    (5, 5, 12, CURRENT_TIMESTAMP),
    (6, 6, 8, CURRENT_TIMESTAMP);


-- ==========================================
-- 6. CARTS
-- ==========================================

INSERT INTO cart (cartID, customerID, createdAt)
VALUES
    (1, 1, CURRENT_TIMESTAMP),
    (2, 2, CURRENT_TIMESTAMP);


-- ==========================================
-- 7. CART ITEMS
-- ==========================================

INSERT INTO cart_item
(cartItemID, cartID, itemID, quantity)
VALUES
    (1, 1, 1, 2),
    (2, 1, 4, 1),
    (3, 2, 5, 1);


-- ==========================================
-- 8. SALES ORDERS
-- ==========================================

INSERT INTO sales_order
(orderID, customerID, orderNumber, timeOrderPlaced)
VALUES
    (1, 1, 10001, CURRENT_TIMESTAMP),
    (2, 2, 10002, CURRENT_TIMESTAMP);


-- ==========================================
-- 9. ORDER ITEMS
-- ==========================================

INSERT INTO order_item
(orderItemID, itemID, orderID, quantity, discount, unitPrice)
VALUES
    (1, 1, 1, 2, 10.00, 35.99),
    (2, 4, 1, 1, 0.00, 15.99),
    (3, 5, 2, 1, 5.00, 65.00);


-- ==========================================
-- 10. PAYMENTS
-- ==========================================

INSERT INTO payment
(paymentID, orderID, amount, paymentStatus, transactionReference)
VALUES
    (1, 1, 80.78, 'Successful', 'TXN-10001'),
    (2, 2, 65.00, 'Pending', 'TXN-10002');