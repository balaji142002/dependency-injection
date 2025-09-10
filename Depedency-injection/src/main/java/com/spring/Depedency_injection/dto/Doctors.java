package com.spring.Depedency_injection.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class Doctors {
	private int id;
	private String name;
	private List<String> qualifications= new ArrayList<String>();
}
