package com;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Component
@ComponentScan(basePackages = "com")
public class DataBaseConnections {

	public void mySqlConnections() {
		System.out.println("This is for MySql connection");
	}

}
