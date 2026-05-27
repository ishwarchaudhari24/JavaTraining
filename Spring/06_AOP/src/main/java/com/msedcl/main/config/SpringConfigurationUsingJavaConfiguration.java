package com.msedcl.main.config;

import java.nio.file.attribute.UserDefinedFileAttributeView;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import com.msedcl.main.aspects.LoggingAspectUsingJavaConfiguration;
import com.msedcl.main.service.UserServiceUsingJavaConfiguration;

@Configuration
@EnableAspectJAutoProxy
public class SpringConfigurationUsingJavaConfiguration 
{
	//Spring Configuration
	//a.Annotaion Based Configuration like @Bean
	//b. Java Configuration
	
	@Bean
	UserServiceUsingJavaConfiguration getUserServiceUsingJavaConfiguration()
	{
		System.out.println("SpringConfigurationUsingJavaConfiguration : getUserServiceUsingJavaConfiguration()");
		return new UserServiceUsingJavaConfiguration();
	}
	
	@Bean
	LoggingAspectUsingJavaConfiguration getLoggingAspectUsingJavaConfiguration()
	{
		System.out.println("SpringConfigurationUsingJavaConfiguration : getLoggingAspectUsingJavaConfiguration()");
		return new LoggingAspectUsingJavaConfiguration();
	}
	
	

}