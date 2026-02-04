
public class Person implements Speakable{
	public int age;
	public String name;
	
	Person(String name, int age) {
		this.age = age;
		this.name = name;
	}

	@Override
	public void speak() {
		if (age >= 2)
			System.out.println("안녕");
		else 
			System.out.println("응애");
		
	}

}

