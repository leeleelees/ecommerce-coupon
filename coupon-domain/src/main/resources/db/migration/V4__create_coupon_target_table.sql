CREATE TABLE coupon_target (
   id BIGINT PRIMARY KEY AUTO_INCREMENT,
   coupon_id BIGINT NOT NULL,
   target_type VARCHAR(20) NOT NULL COMMENT 'ALL, PRODUCT, CATEGORY',
   target_value VARCHAR(255) NOT NULL COMMENT 'product_id, category_id, ...',
   created_at DATETIME NOT NULL DEFAULT (current_timestamp),
   updated_at DATETIME NOT NULL DEFAULT (current_timestamp)
);