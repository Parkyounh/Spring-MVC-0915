package com.example.todo.config;

import org.apache.tomcat.jdbc.pool.DataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "com.example.todo")
public class AppConfig {
   //database 연동(DataSource 활용), jdbcTemplate, view resolver  3개 빈 등록
	@Bean
	public DataSource datasource() {
		DataSource ds = new DataSource();
		ds.setUrl("jdbc:mysql://localhost:3305/todo_db?useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC");
		ds.setUsername("root");
		ds.setPassword("1234");
		ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		return ds;
	}
	
	@Bean
	public JdbcTemplate jdbctemplate(DataSource ds) {
		return new JdbcTemplate(ds);
	}
	
	@Bean
	public ViewResolver viewResolver() {
		InternalResourceViewResolver vr = new InternalResourceViewResolver();
		vr.setPrefix("/WEB-INF/views/");
		vr.setSuffix(".jsp");
		return vr;
		
	}
}
