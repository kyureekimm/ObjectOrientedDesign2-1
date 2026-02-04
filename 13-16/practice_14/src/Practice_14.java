//컴퓨터학과 20220746 김규리
import java.util.Scanner;
public class Practice_14 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String computer;
		String you;
		do {
			System.out.print("컴퓨터의 생성: ");
			computer = sc.next();
			if (computer.equals("가위") || computer.equals("바위") || computer.equals("보")) {
				break;
			}else {
				System.out.println("잘못된 입력입니다. 다시 입력하세요.");
			}
		} while (!(computer.equals("가위") || computer.equals("바위") || computer.equals("보")));
		
		do {
			System.out.print("당신의 입력: ");
			you = sc.next();
			if (you.equals("가위") || you.equals("바위") || you.equals("보")) {
				break;
			}else {
				System.out.println("잘못된 입력입니다. 다시 입력하세요.");
			}
		} while (!(you.equals("가위") || you.equals("바위") || you.equals("보")));
		
		
		int result = 0;
		if(computer.equals(you)) {
			result = 0;
		}
		else if(computer.equals("가위")) {
			if (you.equals("가위")) {
				result = 0;
			}
			else if (you.equals("바위")) {
				result = 1;
			}
			else if (you.equals("보")) {
				result = -1;
			}
		}
		else if(computer.equals("바위")) {
			if (you.equals("가위")) {
				result = -1;
			}
			else if (you.equals("바위")) {
				result = 0;
			}
			else if (you.equals("보")) {
				result = 1;
			}
		}
		else if(computer.equals("보")) {
			if (you.equals("가위")) {
				result = 1;
			}
			else if (you.equals("바위")) {
				result = -1;
			}
			else if (you.equals("보")) {
				result = 0;
			}
		}
		
		if (result == 0) {
			System.out.println("비겼습니다.");
		}
		else if (result == 1) {
			System.out.println("당신이 이겼습니다.");
		}
		else {
			System.out.println("컴퓨터가 이겼습니다.");
		}
		sc.close();

	}

}
