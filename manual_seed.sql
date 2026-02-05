-- RUN THIS IN YOUR MYSQL WORKBENCH IF DATA IS NOT SHOWING
USE sweetshop;

-- Clear existing (Optional - be careful)
-- SET FOREIGN_KEY_CHECKS = 0;
-- TRUNCATE TABLE stock_movement;
-- TRUNCATE TABLE stock_entry;
-- TRUNCATE TABLE product;
-- TRUNCATE TABLE warehouse;
-- TRUNCATE TABLE category;
-- SET FOREIGN_KEY_CHECKS = 1;

-- Seed Categories
INSERT INTO category (category_name) VALUES ('Milk Sweets'), ('Dry Fruit Sweets'), ('Bengali Sweets'), ('Savories');

-- Seed Warehouses
INSERT INTO warehouse (name, location) VALUES ('Main Kitchen', 'Floor 1'), ('Cold Storage', 'Zone B-1'), ('Display Counter 1', 'Main Hall');

-- Seed Products (Assuming IDs 1, 2, 3 correspond to categories above)
INSERT INTO product (product_name, description, category_id) VALUES 
('Rasgulla', 'Iconic Bengali cheese balls in sugar syrup', 3),
('Kaju Katli', 'Thin cashew nut fudge with silver leaf', 2),
('Milk Peda', 'Rich traditional milk solids fudge', 1),
('Ghee Mysore Pak', 'Cardamom flavored porous gram flour fudge', 1);
