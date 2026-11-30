-- Execute como administrador do MySQL. Substitua a senha de exemplo antes de executar.
CREATE DATABASE IF NOT EXISTS infofix CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER IF NOT EXISTS 'infofix_app'@'localhost' IDENTIFIED BY 'TroqueEstaSenha-2026!';
GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, ALTER, INDEX, REFERENCES ON infofix.* TO 'infofix_app'@'localhost';
-- Se preferir um usuário existente, configure DB_USER e DB_PASSWORD.
-- As tabelas são criadas pelo Hibernate na primeira execução.
