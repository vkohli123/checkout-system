CREATE DATABASE IF NOT EXISTS orderdb;
CREATE DATABASE IF NOT EXISTS inventorydb;
CREATE DATABASE IF NOT EXISTS paymentdb;
CREATE DATABASE IF NOT EXISTS notificationdb;
GRANT ALL PRIVILEGES ON orderdb.* TO 'checkout'@'%';
GRANT ALL PRIVILEGES ON inventorydb.* TO 'checkout'@'%';
GRANT ALL PRIVILEGES ON paymentdb.* TO 'checkout'@'%';
GRANT ALL PRIVILEGES ON notificationdb.* TO 'checkout'@'%';
FLUSH PRIVILEGES;

USE inventorydb;
CREATE TABLE IF NOT EXISTS products(id VARCHAR(64) PRIMARY KEY,name VARCHAR(255),description TEXT,price DECIMAL(12,2),stock_quantity INT,image_url VARCHAR(512),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,version BIGINT DEFAULT 0);
CREATE TABLE IF NOT EXISTS inventory_reservations(id BIGINT AUTO_INCREMENT PRIMARY KEY,order_id VARCHAR(128),product_id VARCHAR(64),quantity INT,status VARCHAR(64),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,UNIQUE KEY uk_order_product(order_id,product_id));
INSERT INTO products(id,name,description,price,stock_quantity,image_url) VALUES
('prod_1','AeroPay Terminal','Secure compact checkout terminal.',129.00,200,'/products/terminal.svg'),
('prod_2','Velocity Wallet Pro','Premium digital wallet kit.',249.00,120,'/products/wallet.svg'),
('prod_3','Atlas Checkout SDK','Developer-grade checkout SDK.',79.00,500,'/products/sdk.svg')
ON DUPLICATE KEY UPDATE name=VALUES(name);

USE orderdb;
CREATE TABLE IF NOT EXISTS orders(id VARCHAR(128) PRIMARY KEY,user_id VARCHAR(128),total_amount DECIMAL(12,2),status VARCHAR(64),idempotency_key VARCHAR(255) UNIQUE,failure_reason VARCHAR(512),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP);
CREATE TABLE IF NOT EXISTS order_items(id BIGINT AUTO_INCREMENT PRIMARY KEY,order_id VARCHAR(128),product_id VARCHAR(64),quantity INT,price DECIMAL(12,2));
CREATE TABLE IF NOT EXISTS order_events(id BIGINT AUTO_INCREMENT PRIMARY KEY,order_id VARCHAR(128),event_type VARCHAR(128),message VARCHAR(512),correlation_id VARCHAR(128),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);
CREATE TABLE IF NOT EXISTS outbox_events(id BIGINT AUTO_INCREMENT PRIMARY KEY,aggregate_type VARCHAR(128),aggregate_id VARCHAR(128),event_type VARCHAR(128),payload JSON,status VARCHAR(64),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,processed_at TIMESTAMP NULL);

USE paymentdb;
CREATE TABLE IF NOT EXISTS payments(id VARCHAR(128) PRIMARY KEY,order_id VARCHAR(128),amount DECIMAL(12,2),status VARCHAR(64),idempotency_key VARCHAR(255) UNIQUE,transaction_reference VARCHAR(255),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP);
CREATE TABLE IF NOT EXISTS outbox_events(id BIGINT AUTO_INCREMENT PRIMARY KEY,aggregate_type VARCHAR(128),aggregate_id VARCHAR(128),event_type VARCHAR(128),payload JSON,status VARCHAR(64),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,processed_at TIMESTAMP NULL);

USE notificationdb;
CREATE TABLE IF NOT EXISTS notification_logs(id BIGINT AUTO_INCREMENT PRIMARY KEY,order_id VARCHAR(128),event_type VARCHAR(128),channel VARCHAR(32),recipient VARCHAR(255),status VARCHAR(64),created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP);
