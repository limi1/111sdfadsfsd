/*
Navicat MySQL Data Transfer

Source Server         : 47.104.166.90_3306
Source Server Version : 50727
Source Host           : 47.104.166.90:3306
Source Database       : sys

Target Server Type    : MYSQL
Target Server Version : 50727
File Encoding         : 65001

Date: 2019-10-31 15:29:57
*/

CREATE database if NOT EXISTS `xyg` default character set utf8mb4 collate utf8mb4_unicode_ci;
use `xyg`;

SET NAMES utf8mb4;
-- SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config` (
  `variable` varchar(128) NOT NULL,
  `value` varchar(128) DEFAULT NULL,
  `set_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `set_by` varchar(128) DEFAULT NULL,
  PRIMARY KEY (`variable`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- SET FOREIGN_KEY_CHECKS=1;
commit;