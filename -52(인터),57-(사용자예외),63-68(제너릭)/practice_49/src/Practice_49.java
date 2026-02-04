
import java.util.Scanner;
public class Practice_49 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.print("도형의 정보를 입력하세요 (X좌표, Y좌표): ");
		Shape s = new Shape();
		s.setX(sc.nextInt());
		s.setY(sc.nextInt());
	
		System.out.print("사각형의 정보를 입력하세요 (X좌표, Y좌표, 가로, 세로): ");
		Rectangle r = new Rectangle(sc.nextInt(), sc.nextInt(), sc.nextDouble(), sc.nextDouble());
		
		System.out.print("삼각형의 정보를 입력하세요 (X좌표, Y좌표, 밑변, 높이): ");
		Triangle t = new Triangle(sc.nextInt(), sc.nextInt(), sc.nextDouble(), sc.nextDouble());
		
		System.out.println("\n입력된 정보입니다");
		System.out.println(s.toString());
		r.draw();
		t.draw();
		
		System.out.println();
		System.out.print("중심좌표 이동 거리를 입력하세요 (dx, dy): ");
		
		
		int dx = sc.nextInt();
		int dy = sc.nextInt();
		System.out.println("\n이동된 도형의 정보");
		s.move(dx, dy);
		System.out.println(s.toString());
		r.move(dx, dy);
		r.draw();
		t.move(dx, dy);
		t.draw();
		
		
		sc.close();
		
		
	}

}
