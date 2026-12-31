package com.wm.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;

// UserDetailsServiceAutoConfiguration : Spring Security 기본 계정 끄기
@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class WmApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(WmApiApplication.class, args);
	}

}
