CREATE TABLE coupon_condition (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  coupon_id BIGINT NOT NULL,
  condition_key VARCHAR(50) NOT NULL COMMENT 'MIN_PURCHASE_PRICE, USER_LEVEL, ...',
  condition_value VARCHAR(255) NOT NULL,
  created_at DATETIME NOT NULL DEFAULT (current_timestamp),
  updated_at DATETIME NOT NULL DEFAULT (current_timestamp)
);