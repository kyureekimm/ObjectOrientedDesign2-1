
public class Practice_28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person obj1 = new Person("김동덕", 22, "서울시");
		String s1 = obj1.toString();
		
		Person obj2 = new Person();
		obj2.setName("홍길동");
		obj2.setAge(30);
		obj2.setAddress("제주시");
		String s2 = obj2.toString();
		
		Person obj3 = new Person("성춘향", 16);
		obj3.setAddress("남원시");
		String s3 = obj3.toString();
		
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
	}

}
