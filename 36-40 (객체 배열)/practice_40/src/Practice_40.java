import java.util.Scanner;
public class Practice_40 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.print("학생 숫자를 입력하세요: ");
		int stuNum = sc.nextInt();
		
		Student[] s = new Student[stuNum];
		for(int i = 0; i < s.length; i++) {
			System.out.println(i + 1 + "번 학생의 정보");
			s[i] = new Student();
			System.out.print("이름: ");
			s[i].setName(sc.next());
			System.out.print("학번: ");
			s[i].setSid(sc.nextLong());
			System.out.print("전공: ");
			s[i].setMajor(sc.next());
			System.out.println();
		}
		
		System.out.println("입력된 학생의 정보입니다.");
		for (int i = 0; i < s.length; i++) {
			System.out.println("[" + (i+1) +"] " + s[i].printSafely());
		}
		
		System.out.println();
		System.out.print("\""+ s[1].getName() + "\"학생은 " + "\"" + s2.getName() + "\" 학생과 ");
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
		
		
		
		sc.close();
	}

}
