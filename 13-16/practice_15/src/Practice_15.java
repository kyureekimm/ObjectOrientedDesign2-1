//컴퓨터학과 20220746 김규리
import java.util.Scanner;
public class Practice_15 {
	
	public static int whoswin(String com, String you) {
		 if(com.equals("가위") && you.equals("보") ||
			     com.equals("바위") && you.equals("가위") ||
			     com.equals("보") && you.equals("바위")) {
			 return -1;
		 }
		 else if (com.equals("가위") && you.equals("바위") ||
			     com.equals("바위") && you.equals("보") ||
			     com.equals("보") && you.equals("가위")) {
			 return 1;
		 }
		return 0;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("컴퓨터의 생성: ");
		String computer = sc.next();
		
		System.out.print("당신의 입력: ");
		String you = sc.next();
		
		if (whoswin(computer, you) == -1) {
			System.out.println("컴퓨터가 이겼습니다.");
		}
		else if (whoswin(computer, you) == 1) {
			System.out.println("당신이 이겼습니다.");
		}
		else {
			System.out.println("비겼습니다.");
		}
		
		
		
		sc.close();

	}
}
