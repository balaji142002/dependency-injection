package com.spring.Depedency_injection.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data

@AllArgsConstructor
public class Hospital {
	private int id;
	private String name;
	private String loc;
	private List<Doctors> list;
	public Hospital(List<Doctors> list) {
		super();
		this.list = list;
	}
	public Hospital(int id, String name, String loc) {
		super();
		this.id = id;
		this.name = name;
		this.loc = loc;
	}
}
