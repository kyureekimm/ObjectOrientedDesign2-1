import java.util.Scanner;

public class Practice_16 {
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
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.print("현재 당신의 전적: ");
		int win = 0;
		int lose = 0;
		int dr = 0;
		System.out.println(win + "승 " + lose + "패 " + dr);
		
		String computer;
		String you;
		
		do {
		System.out.print("컴퓨터의 입력: ");
		computer = sc.next();
		
		System.out.print("당신의 입력(가위/바위/보/그만): ");
		you = sc.next();
		if (you.equals("그만")) {
			System.out.println("프로그램을 종료합니다.");
			break;
		}
		
		
		if (whoswin(computer, you) == -1) {
			System.out.println("컴퓨터가 이겼습니다.");
			lose++;
			System.out.print("현재 당신의 전적: ");
			System.out.println(win + "승 " + lose + "패 " + dr);
		}
		else if (whoswin(computer, you) == 1) {
			System.out.println("당신이 이겼습니다.");
			win++;
			System.out.print("현재 당신의 전적: ");
			System.out.println(win + "승 " + lose + "패 " + dr);
		}
		else if (whoswin(computer, you) == 0){
			System.out.println("비겼습니다.");
			dr++;
			System.out.print("현재 당신의 전적: ");
			System.out.println(win + "승 " + lose + "패 " + dr);
		}
		} while (!(you.equals("그만")));
		
		
		sc.close();

	}

}
