
public class Practice_39 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Student s1 = new Student("홍길동", 20111234, "컴퓨터학");
		Student s2 = new Student("성춘향", 20121357, "국문학");
		Student s3 = new Student("이몽룡", 20101357, "컴퓨터학");
		
		System.out.println("1번 학생의 정보");
		System.out.println(s1.printSafely());
		System.out.println("\n2번 학생의 정보");
		System.out.println(s2.printSafely());
		System.out.println("\n3번 학생의 정보");
		System.out.println(s3.printSafely());
		
		System.out.println();
		
		
		System.out.print("\""+ s1.getName() + "\"학생은 " + "\"" + s2.getName() + "\" 학생과 ");
		if (s1.equalsMajor(s2)) {
			System.out.print("전공은 같고, ");
		}
		else {
			System.out.print("전공은 다르고, ");
		}
		if (s1.isSenior(s2) == -1) {
			System.out.print("학번은 빠릅니다.\n");
		}
		else if(s1.isSenior(s2) == 1) {
			System.out.print("학번은 느립니다.\n");
		}
		else {
			System.out.print("학번은 같습니다.\n");
		}
		
		System.out.print("\""+ s1.getName() + "\"학생은 " + "\"" + s3.getName() + "\" 학생과 ");
		if (s1.equalsMajor(s3)) {
			System.out.print("전공은 같고, ");
		}
		else {
			System.out.print("전공은 다르고, ");
		}
		if (s1.isSenior(s3) == -1) {
			System.out.print("학번은 빠릅니다.\n");
		}
		else if(s1.isSenior(s3) == 1) {
			System.out.print("학번은 느립니다.\n");
		}
		else {
			System.out.print("학번은 같습니다.\n");
		}
		
	}

}
