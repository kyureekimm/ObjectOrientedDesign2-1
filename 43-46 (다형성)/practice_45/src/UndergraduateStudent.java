
public class UndergraduateStudent extends Student {

	private int year; // 학년
	
	public UndergraduateStudent() {
		this(0, 100, 4.1, 3);
	}
	public UndergraduateStudent(int id, int tuition, double gpa, int year) {
		super(id, tuition, gpa);
		this.year = year;
	}
	
	public void setYear(int year) {this.year = year;}
	public int getYear() {return year;}

	public String toString() {
		return super.toString() + ", 학년: " + year;
	}
	public int scholarship() {
		return (int)(getTuition() * 0.3);
	}
	
}

