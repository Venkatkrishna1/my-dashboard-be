package com.ot.mt.saas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication(excludeName = {"org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration"})
public class MyDashboardBeApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyDashboardBeApplication.class, args);
	}

}
