package model;

public class Participant { // Represents a participant in the Zumba class
	
	private int pid;
	private String name;
	private String phone;
	private String email;
	private Integer bid; // Batch ID, null if not enrolled in any batch
	
	public Participant() {} // Default constructor
	
	public Participant(int pid, String name, String phone, String email, Integer bid) { // Constructor with all fields
		this.pid = pid;
		this.name = name;
		this.phone = phone;
		this.email = email;
		this.bid = bid;
	}
	
	public Participant(String name, String phone, String email, Integer bid) { // Constructor without pid, used when creating a new participant
		this(0, name, phone, email, bid);
	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Integer getBid() {
		return bid;
	}

	public void setBid(Integer bid) {
		this.bid = bid;
	}
	
		
}
