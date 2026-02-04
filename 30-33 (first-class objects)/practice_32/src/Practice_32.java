import java.util.Scanner;
import java.util.Scanner;
public class Practice_32 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		

		System.out.print("사각형1의 가로를 입력: ");
		int R1w = sc.nextInt();
		System.out.print("사각형1의 세로를 입력: ");
		int R1h = sc.nextInt();
		Square s1 = Square.getInstance(R1w, R1h);
	
		
		System.out.print("사각형2의 가로를 입력: ");
		int R2w = sc.nextInt();
		System.out.print("사각형2의 세로를 입력: ");
		int R2h = sc.nextInt();
		Square s2 = Square.getInstance(R2w, R2h);
		
		if (s1.isSmallerThan(s2)) {
			System.out.println("사각형1이 넓이가 더 작습니다.");
		}else {
			if (s1.area() == s2.area()) {
				System.out.println("두 사각형의 넓이가 같습니다.");
			}else {
			System.out.println("사각형2의 넓이가 더 작습니다.");
			}
		}
		
		
		
		sc.close();
	}

}
