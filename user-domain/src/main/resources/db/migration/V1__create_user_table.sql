CREATE TABLE user (
    `id` bigint PRIMARY KEY AUTO_INCREMENT,
    `name` varchar(50) NOT NULL,
    `email` varchar(100) UNIQUE NOT NULL,
    `password` varchar(255) NOT NULL,
    `created_at` datetime NOT NULL DEFAULT (current_timestamp),
    `updated_at` datetime NOT NULL DEFAULT (current_timestamp)
);