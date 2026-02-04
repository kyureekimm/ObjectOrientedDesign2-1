//컴퓨터학과 20220746 김규리
import java.util.Scanner;
public class Practice_13 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("컴퓨터의 생성: ");
		String computer = sc.next();
		
		System.out.print("당신의 입력: ");
		String you = sc.next();
		
		if(computer.equals("가위")) {
			if (you.equals("가위")) {
				System.out.println("비겼습니다.");
			}
			else if (you.equals("바위")) {
				System.out.println("당신이 이겼습니다.");
			}
			else if (you.equals("보")) {
				System.out.println("컴퓨터가 이겼습니다.");
			}
		}
		
		if(computer.equals("바위")) {
			if (you.equals("가위")) {
				System.out.println("컴퓨터가 이겼습니다.");
			}
			else if (you.equals("바위")) {
				System.out.println("비겼습니다.");
			}
			else if (you.equals("보")) {
				System.out.println("당신이 이겼습니다.");
			}
		}
		
		if(computer.equals("보")) {
			if (you.equals("가위")) {
				System.out.println("당신이 이겼습니다.");
			}
			else if (you.equals("바위")) {
				System.out.println("컴퓨터가 이겼습니다.");
			}
			else if (you.equals("보")) {
				System.out.println("비겼습니다.");
			}
		}
		
		sc.close();

	}
}
