-- Active: 1754152715898@@127.0.0.1@3306@shopee_test
CREATE DATABASE `shopee_test`

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS `shopee_permission`;
CREATE TABLE `shopee_permission` (
    `permission_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'ID quyền',
    `permission_name` VARCHAR(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Tên quyền (mô tả)',
    `permission_key` VARCHAR(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'Chuỗi định danh quyền (dùng trong code)',
    PRIMARY KEY (`permission_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT "Bảng quyền hạn chức năng";

BEGIN;
INSERT INTO `shopee_permission` (`permission_id`, `permission_name`, `permission_key`) VALUES (1, "Quản lý sản phẩm", 'seller:product:manage');
INSERT INTO `shopee_permission` (`permission_id`, `permission_name`, `permission_key`) VALUES (2, "Xem đơn hàng của Shop", 'seller:order:view');
INSERT INTO `shopee_permission` (`permission_id`, `permission_name`, `permission_key`) VALUES (3, "Phản hồi đánh giá", 'seller:review:reply');
INSERT INTO `shopee_permission` (`permission_id`, `permission_name`, `permission_key`) VALUES (4, "Tạo mã giảm giá của shop", 'seller:voucher:create');


INSERT INTO `shopee_permission` (`permission_id`, `permission_name`, `permission_key`) VALUES (10, "Xem sản phẩm", 'buyer:product:manage');
INSERT INTO `shopee_permission` (`permission_id`, `permission_name`, `permission_key`) VALUES (11, "Thêm vào giỏ hàng", 'buyer:cart:add');
INSERT INTO `shopee_permission` (`permission_id`, `permission_name`, `permission_key`) VALUES (12, "Thực hiện thanh toán", 'buyer:order:checkout');
INSERT INTO `shopee_permission` (`permission_id`, `permission_name`, `permission_key`) VALUES (13, "Viết đánh giá sản phẩm", 'buyer:review:create');


INSERT INTO `shopee_permission` (`permission_id`, `permission_name`, `permission_key`) VALUES (50, "Quản lý tài khoản người dùng", 'admin:user:manage');
INSERT INTO `shopee_permission` (`permission_id`, `permission_name`, `permission_key`) VALUES (51, "Quản lý sản phẩm", 'admin:category:manage');
INSERT INTO `shopee_permission` (`permission_id`, `permission_name`, `permission_key`) VALUES (52, "Quản lý sản phẩm", 'admin:report:view');
INSERT INTO `shopee_permission` (`permission_id`, `permission_name`, `permission_key`) VALUES (53, "Quản lý sản phẩm", 'admin:product:moderate');
COMMIT;


DROP TABLE IF EXISTS `shopee_role`;
CREATE TABLE `shopee_role` (
    `role_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'ID vai trò',
    `role_name` VARCHAR(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Tên vai trò',
    `role_key` VARCHAR(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'Chuối định danh vai trò',
    PRIMARY KEY (`role_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='Bảng thông tin vai trò';

BEGIN;
INSERT INTO `shopee_role` (`role_id`, `role_name`, `role_key`) VALUES (1, 'Quản trị viên', 'ADMIN');
INSERT INTO `shopee_role` (`role_id`, `role_name`, `role_key`) VALUES (2, 'Người bán', 'SELLER');
INSERT INTO `shopee_role` (`role_id`, `role_name`, `role_key`) VALUES (3, 'Người mua', 'BUYER');
COMMIT

DROP TABLE IF EXISTS `shopee_role_permission`;
CREATE TABLE `shopee_role_permission` (
    `role_id` BIGINT NOT NULL COMMENT 'ID Vai trò',
    `permission_id` BIGINT NOT NULL COMMENT 'ID Quyền',
    PRIMARY KEY (`role_id`, `permission_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='Bảng liên kết vai trò và quyền hạn';

INSERT INTO `shopee_role_permission` (`role_id`, `permission_id`) VALUES (2, 1);
INSERT INTO `shopee_role_permission` (`role_id`, `permission_id`) VALUES (2, 2);
INSERT INTO `shopee_role_permission` (`role_id`, `permission_id`) VALUES (2, 3);
INSERT INTO `shopee_role_permission` (`role_id`, `permission_id`) VALUES (2, 4);

INSERT INTO `shopee_role_permission` (`role_id`, `permission_id`) VALUES (3, 10);
INSERT INTO `shopee_role_permission` (`role_id`, `permission_id`) VALUES (3, 11);
INSERT INTO `shopee_role_permission` (`role_id`, `permission_id`) VALUES (2, 12);
INSERT INTO `shopee_role_permission` (`role_id`, `permission_id`) VALUES (2, 13);


DROP TABLE IF EXISTS `shopee_user`;
CREATE TABLE `shopee_user` (
    `user_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'ID người dùng',
    `login_name` VARCHAR(30) NOT NULL COMMENT 'Tên đăng nhập',
    `password` VARCHAR(64) DEFAULT NULL COMMENT 'Mật khẩu đã mã hóa',
    `status` CHAR(1) DEFAULT '0' COMMENT 'Trạng thái (0: hoạt động, 1: khóa)',
    `del_flag` CHAR(1) DEFAULT '0' COMMENT 'Cờ xóa (0: tồn tại, 1: đã xóa)',
    PRIMARY KEY (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='Bảng thông tin người dùng';

BEGIN;
INSERT INTO `shopee_user` (`user_id`, `login_name`, `password`, `status`, `del_flag`) VALUES (1, 'shopee_admin', '$2a$10$SnMMruuW0mEEKNMqREDb0e4jfaqJeZVi0FjxQRwq.9A7PM6Z0xo5W', '0', '0');
INSERT INTO `shopee_user` (`user_id`, `login_name`, `password`, `status`, `del_flag`) VALUES (2, 'shopthoitrang', '$2a$10$96vbFKuEmM1obg1bPqevdOJybTp2cAesJZ5UjBqR797qxnVwx12Wi', '0', '0');
INSERT INTO `shopee_user` (`user_id`, `login_name`, `password`, `status`, `del_flag`) VALUES (3, 'nguyenvana', '$2a$10$B0pzjv4hmZQB1ydsaDTvZ.Cvyq4.kOty2/ghrcVKhetsTD1SkJaIu', '0', '0');
INSERT INTO `shopee_user` (`user_id`, `login_name`, `password`, `status`, `del_flag`) VALUES (4, 'shopgiadung', '$2a$10$abcdefg...', '0', '0');
COMMIT;

DROP TABLE IF EXISTS `shopee_user_role`;
CREATE TABLE `shopee_user_role` (
    `user_id` BIGINT NOT NULL COMMENT 'ID Người dùng',
    `role_id` BIGINT NOT NULL COMMENT 'ID Vai trò',
    PRIMARY KEY (`user_id`, `role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='Bảng thông tin người dùng';

BEGIN;
INSERT INTO `shopee_user_role` (`user_id`, `role_id`) VALUES (1, 1);

INSERT INTO `shopee_user_role` (`user_id`, `role_id`) VALUES (2, 2);
INSERT INTO `shopee_user_role` (`user_id`, `role_id`) VALUES (3, 3);

INSERT INTO `shopee_user_role` (`user_id`, `role_id`) VALUES (4, 2);
INSERT INTO `shopee_user_role` (`user_id`, `role_id`) VALUES (4, 3);
COMMIT;

SET FOREIGN_KEY_CHECKS = 1;



CREATE TABLE persistent_logins (
    username VARCHAR(64) NOT NULL,
    series VARCHAR(64) PRIMARY KEY,
    token VARCHAR(64) NOT NULL,
    last_used TIMESTAMP NOT NULL
);