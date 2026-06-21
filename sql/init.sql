CREATE TABLE IF NOT EXISTS user (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL,
  password VARCHAR(128) NOT NULL,
  phone VARCHAR(20) DEFAULT NULL,
  email VARCHAR(100) DEFAULT NULL,
  create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS product (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(200) NOT NULL,
  description TEXT,
  price DECIMAL(10,2) NOT NULL,
  stock INT DEFAULT 0,
  image VARCHAR(500) DEFAULT NULL
);

CREATE TABLE IF NOT EXISTS seckill (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  product_id BIGINT NOT NULL,
  seckill_price DECIMAL(10,2) NOT NULL,
  stock INT NOT NULL DEFAULT 0,
  start_time TIMESTAMP NOT NULL,
  end_time TIMESTAMP NOT NULL,
  status TINYINT DEFAULT 1
);

CREATE TABLE IF NOT EXISTS orders (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  order_no VARCHAR(50) NOT NULL,
  user_id BIGINT NOT NULL,
  product_id BIGINT NOT NULL,
  seckill_id BIGINT DEFAULT NULL,
  price DECIMAL(10,2) NOT NULL,
  quantity INT DEFAULT 1,
  status TINYINT DEFAULT 0,
  create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  pay_time TIMESTAMP DEFAULT NULL
);

MERGE INTO product (id, name, description, price, stock, image) KEY(id) VALUES
(1, 'iPhone 15 Pro Max', 'Apple A17 Pro芯片 256GB', 9999.00, 100, 'https://via.placeholder.com/200');
MERGE INTO product (id, name, description, price, stock, image) KEY(id) VALUES
(2, 'MacBook Air M3', 'Apple M3芯片 16GB 512GB', 12999.00, 50, 'https://via.placeholder.com/200');
MERGE INTO product (id, name, description, price, stock, image) KEY(id) VALUES
(3, 'AirPods Pro 2', '主动降噪 自适应音频', 1899.00, 200, 'https://via.placeholder.com/200');

MERGE INTO seckill (id, product_id, seckill_price, stock, start_time, end_time, status) KEY(id) VALUES
(1, 1, 5999.00, 10, '2026-06-21 20:00:00', '2026-06-21 23:59:59', 1);
MERGE INTO seckill (id, product_id, seckill_price, stock, start_time, end_time, status) KEY(id) VALUES
(2, 2, 8999.00, 5, '2026-06-21 20:00:00', '2026-06-21 23:59:59', 1);
