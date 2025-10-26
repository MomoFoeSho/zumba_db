package model;

public class Batch {
	
	private int bid;
	private String name;
	private String startTime;
	private String endTime;
	private int capacity;
	
	public Batch() {} // Default constructor
	public Batch(int bid, String name, String startTime, String endTime, int capacity) { // Constructor with all fields
		this.bid = bid;
		this.name = name;
		this.startTime = startTime;
		this.endTime = endTime;
		this.capacity = capacity;
	}
	
	public Batch(String name, String startTime, String endTime, int capacity) { // Constructor without bid, used when creating a new batch
		this(0, name, startTime, endTime, capacity);
	}
	public int getBid() {
		return bid;
	}
	public void setBid(int bid) {
		this.bid = bid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}

	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}
	public String getEndTime() {
		return endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}
	public int getCapacity() {
		return capacity;
	}
	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
	
	

}
