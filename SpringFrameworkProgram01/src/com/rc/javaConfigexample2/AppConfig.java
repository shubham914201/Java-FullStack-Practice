package com.rc.javaConfigexample2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
     @Bean
	public Sim getSim() {
		return new Sim(9823457860L);
	}
	@Bean
	public Mobile getMobile() {
		return new Mobile("vivo",23456.0,getSim());
	}
}
