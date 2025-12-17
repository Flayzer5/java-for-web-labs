package com.example.lab1;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("com.example.lab1")
@PropertySource("classpath:app.properties")
public class SpringConfig {
}
