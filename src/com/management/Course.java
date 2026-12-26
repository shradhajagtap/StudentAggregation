package com.management;

public class Course {
	
	private String courseName;
	private String Duration;
	
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getDuration() {
		return Duration;
	}
	public void setDuration(String duration) {
		Duration = duration;
	}
	
	@Override
	public String toString() {
		return "Course [courseName=" + courseName + ", Duration=" + Duration + "]";
	}
	
	
	

}
