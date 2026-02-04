import java.util.Scanner;
public class Practice_55 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		int n1 = 0, n2 = 0;
		
		boolean isDone = false;
		
		while (isDone != true) {
			try {
			System.out.print("1번 피연산자를 입력하세요: ");
			String str = sc.next();
			
			n1 = Integer.parseInt(str);
			}
			catch (NumberFormatException e){
				System.out.println("잘못된 형식의 숫자입니다. 다시 입력하세요.");
				continue;
			}
			isDone = true;
		}
		
		isDone = false;
		while (isDone != true) {
			try {
			System.out.print("2번 피연산자를 입력하세요: ");
			String str = sc.next();
			
			n2 = Integer.parseInt(str);
			}
			catch (NumberFormatException e){
				System.out.println("잘못된 형식의 숫자입니다. 다시 입력하세요.");
				continue;
			}
			isDone = true;
		}
		System.out.println(n1 + " + " + n2 + " = " + (n1 + n2));

		sc.close();
	}

}
