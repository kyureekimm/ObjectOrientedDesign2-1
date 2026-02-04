
public class Person {
	private String name;
	private int age;
	private String address;
	
	Person() {
		this("-1", -1, "-1");
	}
	Person(String name) {
		this(name, -1, "-1");
	}
	Person(String name, int age) {
		this(name, age, "-1");
	}
	Person(String name, int age, String address) {
		this.name = name;
		this.age = age;
		this.address = address;
	}
	
	public void setName(String n) {name = n;}
	public String getName() {return name;}
	
	public void setAge(int a) {age = a;}
	public int getAge() {return age;}
	
	public void setAddress(String address) {this.address = address;}
	public String getAddress() {return address;}
	
	public String toString() {
		return ("이름: "+getName()+", 나이: "+getAge()+", 주소: "+getAddress());
	}
}
