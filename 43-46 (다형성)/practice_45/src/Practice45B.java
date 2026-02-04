
public class Practice45B {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student[] s = new Student[3];
		
		s[0] = new Student();
		s[1] = new UndergraduateStudent();
		s[2] = new GraduateStudent();
		
		s[0].setId(1111);
		s[1].setId(2222);
		s[2].setId(3333);
		
		printAll(s);
	}
	public static void printAll(Student[] s) {
		for (int i = 0; i < s.length; i++) {
			System.out.println(s[i].toString());
		}
	}

}
