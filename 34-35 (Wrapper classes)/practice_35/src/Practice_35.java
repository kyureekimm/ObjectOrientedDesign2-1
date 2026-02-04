import java.util.Scanner;
public class Practice_35 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		System.out.print("1번째 순서쌍 x좌표: ");
		int x1 = sc.nextInt();
		System.out.print("1번째 순서쌍 y좌표: ");
		int y1 = sc.nextInt();
		Pair p1 = new Pair(x1, y1);
		
		
		System.out.print("2번째 순서쌍 x좌표: ");
		int x2 = sc.nextInt();
		System.out.print("2번째 순서쌍 y좌표: ");
		int y2 = sc.nextInt();
		Pair p2 = new Pair(x2, y2);
		
		System.out.print("입력된 1번 순서쌍: ");
		System.out.println(p1.toString());
		System.out.print("입력된 2번 순서쌍: ");
		System.out.println(p2.toString());
		System.out.print("덧셈 결과: ");
		System.out.println(Pair.add(p1, p2));
		System.out.print("뺄셈 결과: ");
		System.out.println(Pair.sub(p1, p2));
		System.out.print("곱셈 결과: ");
		System.out.println(Pair.mult(p1, p2));
		System.out.print("나눗셈 결과: ");
		System.out.println(Pair.div(p1, p2));
		
		
		sc.close();
	}

}
