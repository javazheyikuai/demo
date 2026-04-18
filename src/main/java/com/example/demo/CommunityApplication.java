package com.example.demo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 应用程序入口类
 * 用于启动 Spring Boot 应用
 */
@SpringBootApplication // 标记为 Spring Boot 应用
@MapperScan("com.example.demo.mapper") // 扫描 Mapper 接口所在的包
public class CommunityApplication {

	/**
	 * 主方法，应用程序的入口点
	 * @param args 命令行参数
	 */
	public static void main(String[] args) {
		// 启动 Spring Boot 应用
		SpringApplication.run(CommunityApplication.class, args);
	}

}
