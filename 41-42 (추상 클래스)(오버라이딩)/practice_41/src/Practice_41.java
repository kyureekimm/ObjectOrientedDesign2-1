import java.util.Scanner;
public class Practice_41 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		Shape s = new Shape();
		System.out.print("도형의 X좌표를 입력하세요: ");
		s.x = sc.nextInt();
		System.out.print("도형의 Y좌표를 입력하세요: ");
		s.y = sc.nextInt();
		System.out.println();
		
		Rectangle r = new Rectangle();
		System.out.print("사각형의 X좌표를 입력하세요: ");
		r.x = sc.nextInt();
		System.out.print("사각형의 Y좌표를 입력하세요: ");
		r.y = sc.nextInt();
		System.out.print("사각형의 가로를 입력하세요: ");
		r.width = sc.nextDouble();
		System.out.print("사각형의 세로를 입력하세요: ");
		r.length = sc.nextInt();
		System.out.println();
		
		Triangle t = new Triangle();
		System.out.print("삼각형의 X좌표를 입력하세요: ");
		t.x = sc.nextInt();
		System.out.print("삼각형의 Y좌표를 입력하세요: ");
		t.y = sc.nextInt();
		System.out.print("삼각형의 가로를 입력하세요: ");
		t.base = sc.nextDouble();
		System.out.print("삼각형의 세로를 입력하세요: ");
		t.height = sc.nextInt();
		
		System.out.println("\n입력된 도형의 정보입니다");
		System.out.println(s.toString());
		System.out.println("\n입력된 사각형의 정보입니다");
		System.out.println(r.toString());
		System.out.println("\n입력된 삼각형의 정보입니다");
		System.out.println(t.toString());
		
		sc.close();
		
	}

}
