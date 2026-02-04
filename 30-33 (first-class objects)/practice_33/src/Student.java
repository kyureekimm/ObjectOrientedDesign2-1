
public class Student extends Person {
	private long sid;
	private String major;
	
	Student() {
		this("-1", -1, "-1");
	}
	Student(String name) {
		this(name, -1, "-1");
	}
	Student(String name, long sid) {
		this(name, sid, "-1");
	}
	Student(String name, long sid, String major) {
		super(name);
		this.sid = sid;
		this.major = major;
	}
	
	
	public void setSid(long s) {sid = s;}
	public long getSid() {return sid;}
	
	public void setMajor(String m) {major = m;}
	public String getMajor() {return major;}
	
	public boolean isTheSame(Student s) {
		if (getSid() == s.getSid()) {
			return true;
		}
		return false;
	}
	
	
	
	public String printSafely() {
		return ("이름: "+getName()+", 학번: "+getSid()+", 전공: "+getMajor());
	}
}
