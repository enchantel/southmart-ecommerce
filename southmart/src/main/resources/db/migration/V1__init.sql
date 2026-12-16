-- Add columns to the existing product table
ALTER TABLE product
ADD COLUMN sellerID INTEGER,
ADD COLUMN description VARCHAR(255);

-- Add the seller foreign key
ALTER TABLE product
ADD CONSTRAINT fk_product_seller
FOREIGN KEY (sellerID)
REFERENCES users(userID);


-- ITEM
CREATE TABLE item (
    itemID INTEGER PRIMARY KEY,
    productID INTEGER NOT NULL,
    item_size VARCHAR(5) NOT NULL,
    item_colour VARCHAR(255),
    item_picture VARCHAR(255),
    item_price NUMERIC(10,2) NOT NULL,

    CONSTRAINT fk_item_product
        FOREIGN KEY (productID)
        REFERENCES product(productID)
);


-- INVENTORY
CREATE TABLE inventory (
    inventoryID INTEGER PRIMARY KEY,
    itemID INTEGER NOT NULL UNIQUE,
    quantity INTEGER NOT NULL,
    updatedAt TIMESTAMP,

    CONSTRAINT fk_inventory_item
        FOREIGN KEY (itemID)
        REFERENCES item(itemID)
);


-- CART
CREATE TABLE cart (
    cartID INTEGER PRIMARY KEY,
    customerID INTEGER NOT NULL,
    createdAt TIMESTAMP,

    CONSTRAINT fk_cart_customer
        FOREIGN KEY (customerID)
        REFERENCES users(userID)
);


-- CART ITEM
CREATE TABLE cart_item (
    cartItemID INTEGER PRIMARY KEY,
    cartID INTEGER NOT NULL,
    itemID INTEGER NOT NULL,
    quantity INTEGER NOT NULL,

    CONSTRAINT fk_cart_item_cart
        FOREIGN KEY (cartID)
        REFERENCES cart(cartID),

    CONSTRAINT fk_cart_item_item
        FOREIGN KEY (itemID)
        REFERENCES item(itemID)
);


-- SALES ORDER
CREATE TABLE sales_order (
    orderID INTEGER PRIMARY KEY,
    customerID INTEGER NOT NULL,
    orderNumber INTEGER NOT NULL,
    timeOrderPlaced TIMESTAMP,

    CONSTRAINT fk_sales_order_customer
        FOREIGN KEY (customerID)
        REFERENCES users(userID)
);


-- PAYMENT
CREATE TABLE payment (
    paymentID INTEGER PRIMARY KEY,
    orderID INTEGER NOT NULL,
    amount NUMERIC(10,2) NOT NULL,
    paymentStatus BOOLEAN,
    transactionReference VARCHAR(255),

    CONSTRAINT fk_payment_sales_order
        FOREIGN KEY (orderID)
        REFERENCES sales_order(orderID)
);


-- ORDER ITEM
CREATE TABLE order_item (
    orderItemID INTEGER PRIMARY KEY,
    itemID INTEGER NOT NULL,
    orderID INTEGER NOT NULL,
    quantity INTEGER NOT NULL,
    discount NUMERIC(5,2),
    unitPrice NUMERIC(10,2) NOT NULL,

    CONSTRAINT fk_order_item_item
        FOREIGN KEY (itemID)
        REFERENCES item(itemID),

    CONSTRAINT fk_order_item_sales_order
        FOREIGN KEY (orderID)
        REFERENCES sales_order(orderID)
);