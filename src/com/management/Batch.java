package com.management;

public class Batch {
	
	private char batch;
	private int batchNumber;
	private Faculty f;
	
	public char getBatch() {
		return batch;
	}
	public void setBatch(char batch) {
		this.batch = batch;
	}
	public int getBatchNumber() {
		return batchNumber;
	}
	public void setBatchNumber(int batchNumber) {
		this.batchNumber = batchNumber;
	}
	
	
	public Faculty getF() {
		return f;
	}
	public void setF(Faculty f) {
		this.f = f;
	}
	@Override
	public String toString() {
		return "Batch [batch=" + batch + ", batchNumber=" + batchNumber + ", f=" + f + "]";
	}
	
	
	
	

}
