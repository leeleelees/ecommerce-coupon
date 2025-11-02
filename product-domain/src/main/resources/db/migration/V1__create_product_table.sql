CREATE TABLE `product` (
       `id` bigint PRIMARY KEY AUTO_INCREMENT,
       `name` varchar(255) NOT NULL,
       `description` text,
       `price` decimal NOT NULL,
       `stock` int NOT NULL DEFAULT 0,
       `category` varchar(50) NOT NULL,
       `is_active` boolean DEFAULT true,
       `created_at` datetime NOT NULL DEFAULT (current_timestamp),
       `updated_at` datetime NOT NULL DEFAULT (current_timestamp)
);