CREATE TABLE `coupon_product` (
      `id` bigint PRIMARY KEY AUTO_INCREMENT,
      `coupon_id` bigint NOT NULL,
      `product_id` bigint NOT NULL,
      `product_name` bigint NOT NULL,
      `product_category` bigint NOT NULL,
      `product_price` bigint NOT NULL,
      `created_at` datetime NOT NULL DEFAULT (current_timestamp),
      `updated_at` datetime NOT NULL DEFAULT (current_timestamp)
);