DROP DATABASE IF EXISTS `system`;
CREATE DATABASE `system`;
use `system`;

DROP TABLE IF EXISTS `book_fenlei`;
CREATE TABLE `book_fenlei` (
`id` int(10) NOT NULL AUTO_INCREMENT COMMENT 'ID',
`book_leixing` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '图书类型名称',
PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='图书分类表';


DROP TABLE IF EXISTS `book_xinxi`;
CREATE TABLE `book_xinxi` (
`id` int(10) NOT NULL AUTO_INCREMENT COMMENT 'ID',
`book_fengmian` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '图书封面',
`book_mingcheng` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '图书名称',
`book_jiage` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '图书价格',
`isbn_hao` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT 'ISBN号',
`book_zuozhe` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '图书作者',
`book_chubanshe` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '出版社',
`book_shengyushuliang` int(10) DEFAULT 0 COMMENT '剩余数量',
`book_suoshufenlei` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '所属分类',
`book_fenlei_id` int(10) DEFAULT NULL COMMENT '图书分类ID',
PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='图书信息表';


DROP TABLE IF EXISTS `jieyue_guanli`;
CREATE TABLE `jieyue_guanli` (
`id` int(10) NOT NULL AUTO_INCREMENT COMMENT 'ID',
`user_jieyue` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '借阅用户',
`book_jieyue` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '借阅书籍',
`time_jieyue` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '借阅时间',
`time_guihuan` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '归还时间',
`zhuangtai_jieyue` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '借阅状态',
`student_id` int(10) DEFAULT NULL COMMENT '学生ID',
PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='借阅管理表';


DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin` (
`id` int(10) NOT NULL AUTO_INCREMENT COMMENT 'ID',
`username` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '账号',
`password` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '密码',
`name` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '名称',
`avatar` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '头像',
`role` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT 'admin' COMMENT '角色标识',
PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='管理员表';

INSERT INTO `admin` (username, password, name, avatar, role) VALUES ('admin', '123456', '管理员', 'http://localhost:9090/files/qy-default.png', 'admin');

DROP TABLE IF EXISTS `student`;
CREATE TABLE `student` (
`id` int(10) NOT NULL AUTO_INCREMENT COMMENT 'ID',
`username` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '账号',
`password` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '密码',
`name` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '名称',
`avatar` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '头像',
`phone` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '手机',
`email` varchar(255) COLLATE utf8mb4_unicode_ci COMMENT '邮箱',
`role` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT 'student' COMMENT '角色标识',
PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='学生表';


