
public class Student extends Person {
	private long sid;
	private String major;
	
	public void setSid(long s) {sid = s;}
	public long getSid() {return sid;}
	
	public void setMajor(String m) {major = m;}
	public String getMajor() {return major;}
	
	Student() {
		super();
		this.sid = -1;
		this.major = "모름";
	}
	Student(String name) {
		super(name);
		this.sid = -1;
		this.major = "모름";
	}
	Student(String name, long sid) {
		super(name, -1);
		this.sid = sid;
		this.major = "모름";
	}
	Student(String name, long sid, String major) {
		super(name, -1, "모름");
		this.sid = sid;
		this.major = major;
	}
	
	public String toString() {
		return (super.toString() + 
				", 학번: "+getSid()+
				", 전공: "+getMajor());
	}
	public String printSafely() {
		return ("이름: "+getName()+", 학번: "+getSid()+", 전공: "+getMajor());
	}
	
	public int isSenior(Student s) {
		if (sid < s.sid) {
			return -1;
		}
		else if (sid == s.sid) {
			return 0;
		}
		else
			return 1;
	}
	
	public boolean equalsMajor(Student s) {
		if (major.equals(s.major)) {
			return true;
		}
		else
			return false;
	}
	
}
