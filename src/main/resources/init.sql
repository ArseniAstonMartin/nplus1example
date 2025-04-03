-- Создаём таблицу client, если её нет
CREATE TABLE IF NOT EXISTS clients (
                                      id   INT PRIMARY KEY,
                                      name VARCHAR(100)
);

-- Создаём таблицу payment, если её нет
CREATE TABLE IF NOT EXISTS payments (
                                       id         INT PRIMARY KEY,
                                       amount     DECIMAL(10,2),
                                       client_id  INT,
                                       FOREIGN KEY (client_id) REFERENCES client(id)
);

-- Вставляем 50 клиентов с id от 1 до 50:
-- Используем generate_series для генерации
INSERT INTO clients (id, name)
SELECT i, 'Client ' || i
FROM generate_series(1, 50) AS i;

-- Вставляем 500 платежей:
-- id от 1 до 500, random() для суммы и ссылки на случайного клиента
INSERT INTO payments (id, amount, client_id)
SELECT i,
       ROUND((RANDOM() * 1000 + 100)::NUMERIC, 2) AS amount,
       FLOOR(RANDOM() * 50 + 1)::INT          AS client_id
FROM generate_series(1, 500) AS i;
