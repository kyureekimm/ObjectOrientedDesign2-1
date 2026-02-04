
public class Practice45A {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
		
		
		
		Student s1 = new Student(1111, 100, 3.2);
		UndergraduateStudent s2 = new UndergraduateStudent(2222, 100, 4.1, 3);
		GraduateStudent s3 = new GraduateStudent(3333, 100, 3.4, "SE");
		
		
		Student[] array = new Student[3];
		
		array[0] = s1;
		array[1] = s2;
		array[2] = s3;
		
		printAll(array);
	}
	public static void printAll(Student[] s) {
		for (int i = 0; i < s.length; i++) {
			System.out.println(s[i].toString());
		}
	}

}
