package com.management;

public class Student {
	
	private int id;
	private String name;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}
	
	
	public static void main(String[] args) {
		
		Course c = new Course();
		c.setCourseName("Java full stack");
		c.setDuration("6 months");
		
		Faculty f = new Faculty();
		f.setName("Faculty name");
		f.setC(c);
		
		Batch b = new Batch();
		b.setBatch('A');
		b.setBatchNumber(75);
		b.setF(f);
		
		System.out.println(c);
		System.out.println(f);
		System.out.println(b);
	
	}
}
