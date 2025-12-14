package com.bookapp.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


//java based configuration
@Configuration
public class AppConfig {
	
	// for inbuilt classes
	// create any method that is annotated with @Bean
	// this is called as bean definition
	// this is just to create an object of ModelMapper
	// bean name is the method name
	@Bean
	ModelMapper mapper(){
		return new ModelMapper();
	}

}






