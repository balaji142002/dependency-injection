package com.spring.Depedency_injection.dto;

import lombok.Data;

@Data
public class Car {
	private int id;
	private String name;
	private String price;
	private Engine engine;
}
