CREATE TABLE `coupon_user` (
   `id` bigint PRIMARY KEY AUTO_INCREMENT,
   `coupon_id` bigint NOT NULL,
   `user_id` bigint NOT NULL,
   `code` varchar(20) UNIQUE NOT NULL,
   `status` varchar(10) NOT NULL COMMENT 'ISSUED, USED, EXPIRED',
   `expires_at` datetime NOT NULL,
   `used_at` datetime,
   `created_at` datetime NOT NULL DEFAULT (current_timestamp),
   `updated_at` datetime NOT NULL DEFAULT (current_timestamp)
);