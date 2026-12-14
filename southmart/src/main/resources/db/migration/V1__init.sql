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