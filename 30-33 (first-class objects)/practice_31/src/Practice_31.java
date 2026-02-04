import java.util.Scanner;
public class Practice_31 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		Square obj1 = new Square();
		System.out.print("사각형1의 가로를 입력: ");
		obj1.setWidth(sc.nextInt());
		System.out.print("사각형1의 세로를 입력: ");
		obj1.setHeight(sc.nextInt());
		
		Square obj2 = new Square();
		System.out.print("사각형2의 가로를 입력: ");
		obj2.setWidth(sc.nextInt());
		System.out.print("사각형2의 세로를 입력: ");
		obj2.setHeight(sc.nextInt());
		
		if (obj1.isSmallerThan(obj2)) {
			System.out.println("사각형1의 넓이가 더 작습니다.");
		}else {
			if (obj1.area() == obj2.area()) {
				System.out.println("두 사각형의 넓이가 같습니다.");
			}else {
			System.out.println("사각형2의 넓이가 더 작습니다.");
			}
		}
		
		sc.close();
	}

}
