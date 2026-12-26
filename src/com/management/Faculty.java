package com.management;

public class Faculty {
	
	private String name;
	private Course c;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Course getC() {
		return c;
	}
	public void setC(Course c) {
		this.c = c;
	}
	@Override
	public String toString() {
		return "Faculty [name=" + name + ", c=" + c + "]";
	}
	
	
	
}
