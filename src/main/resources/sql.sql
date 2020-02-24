CREATE TABLE IF NOT EXISTS `star`(
   `star_id` INT UNSIGNED AUTO_INCREMENT,
   `user_id` INT NOT NULL,
   `star_code` VARCHAR(20) NOT NULL,
   `chapter_id` VARCHAR(100),
   `chapter_name` VARCHAR(40),
   `star_name` VARCHAR(100) NOT NULL,
   `star_source` VARCHAR(45),
   `star_source_code` VARCHAR(20) NOT NULL,
   PRIMARY KEY ( `star_id` )
)ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE IF NOT EXISTS `user`(
   `user_id` INT UNSIGNED AUTO_INCREMENT,
   `user_code` VARCHAR(20) NOT NULL,
   `user_name` VARCHAR(100) NOT NULL,
   `password` VARCHAR(20) NOT NULL,
   PRIMARY KEY ( `user_id` )
)ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE IF NOT EXISTS `history_star`(
   `history_star_id` INT UNSIGNED AUTO_INCREMENT,
   `user_id` INT UNSIGNED NOT NULL,
   `star_id` INT UNSIGNED NOT NULL,
   `chapter` VARCHAR(100) NOT NULL,
   `last_check_date` DATE,
   PRIMARY KEY ( `history_star_id` )
)ENGINE=InnoDB DEFAULT CHARSET=utf8;