package models;

public class Batch {
	private int bid;
	private String bname;
	private Faculty faculty;
	public Faculty getFaculty() {
		return faculty;
	}
	public void setFaculty(Faculty faculty) {
		this.faculty = faculty;
	}
	public int getBid() {
		return bid;
	}
	public void setBid(int bid) {
		this.bid = bid;
	} 
	public String getName() {
		return bname;
	}
	public void setBname(String name) {
		this.bname = name; 
	}
	@Override
	public String toString() {
		return "Batch [bid=" + bid + ", name=" + bname + ", faculty=" + faculty + "]";
	}

	

}
