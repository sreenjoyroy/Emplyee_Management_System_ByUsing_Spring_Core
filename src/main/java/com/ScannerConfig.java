package com;

import java.util.Scanner;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class ScannerConfig {
	
	@Bean
	public Scanner scannerBean() {
		return new Scanner(System.in);
	}
	@Bean
	public Scanner scannerBeans() {
		return new Scanner(System.in);
	}
}
