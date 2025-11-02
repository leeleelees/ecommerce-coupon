DELETE FROM coupon_target WHERE target_type IN ('CATEGORY', 'PRODUCT', 'SPECIFIC_USER');

ALTER TABLE coupon_target MODIFY COLUMN target_type VARCHAR(20) NOT NULL COMMENT 'ALL, FIRST_ORDER, USER_LEVEL';

ALTER TABLE coupon_target MODIFY COLUMN target_value VARCHAR(255) NOT NULL COMMENT 'user_level: GOLD/PLATINUM, first_order: true, all: empty';