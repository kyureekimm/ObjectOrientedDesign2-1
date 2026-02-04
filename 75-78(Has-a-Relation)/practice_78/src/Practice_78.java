import java.util.Scanner;
public class Practice_78 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("입력을 원하는 영화의 편수를 입력하세요: ");
		int num = sc.nextInt();
		Movie[] m = new Movie[num];
		for (int i = 0; i < num; i++) {
			System.out.print(i+1 + "번 영화정보를 입력하세요: ");
			String title = sc.next();
			String direc = sc.next();
			Date d = new Date(sc.nextInt(), sc.nextInt(), sc.nextInt());
			m[i] = new Movie(title, direc, d);
		}
		
		System.out.println("\n입력된 영화 정보입니다.");
		for (int i = 0; i < m.length; i++) {
			System.out.println(m[i].toString());
		}
		System.out.println();
		
		int earliest = 0;
		for (int i = 1; i < m.length; i++) {
			if(m[i].getViewDay().compareDate(m[earliest].getViewDay(), m[i].getViewDay()) == 1) {
				earliest = i;
			}
		}
		
		System.out.println("관람일이 가장 빠른 영화는 \"" + m[earliest].getTitle() + "\"입니다.");
		
		

		sc.close();
	}

}
