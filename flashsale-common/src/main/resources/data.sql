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
