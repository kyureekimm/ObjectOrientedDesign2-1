
public class Practice_29 {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Student stu1 = new Student("김동덕", 20132468, "컴퓨터학");
		stu1.setAge(22);
		stu1.setAddress("서울시");
		
		Student stu2 = new Student("홍길동", 20111234);
		stu2.setMajor("컴퓨터학");
		stu2.setAge(30);
		stu2.setAddress("제주시");
	
		
		Student stu3 = new Student();
		stu3.setName("성춘향");
		stu3.setSid(20121357);
		stu3.setMajor("국문학");
		stu3.setAge(16);
		stu3.setAddress("남원시");
	
		System.out.println(stu1.toString());
		System.out.println(stu2.toString());
		System.out.println(stu3.toString());
		System.out.println(stu1.printSafely());
		System.out.println(stu2.printSafely());
		System.out.println(stu3.printSafely());
		
	}

}
