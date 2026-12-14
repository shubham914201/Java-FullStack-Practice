package com.rc.javaconfigex1;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

	@Configuration
	public class AppConfig {
		  @Bean
	     public Airport getAirport() {
	    	 return new Airport();
	     }
	}

