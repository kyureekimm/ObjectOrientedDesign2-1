import java.util.Scanner;
public class Practice_59 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		String com, you;
		
		try {
			//System.out.print("컴퓨터의 생성: ");
			//그냥 이안에서 정의해도됨. - String com = getInput(sc);
			com = getInput(sc);
			//System.out.print("당신의 입력: ");
			you = getInput(sc);
			
			if (whoswin(com, you) == -1) {
				System.out.println("컴퓨터가 이겼습니다.");
			}
			else if (whoswin(com,you) == 1) {
				System.out.println("당신이 이겼습니다.");
			}
			else {
				System.out.println("비겼습니다.");
			}
			
		}
		catch (InvalidInputException e) {
			System.out.println("잘못된 입력입니다.");
			return;
		}
	
		
	}
	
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
	
	public static String getInput(Scanner s) throws InvalidInputException {
		
		String input = s.next();
		
		if(!(input.equals("가위") || input.equals("바위") || input.equals("보"))) {
			InvalidInputException e = new InvalidInputException();
			throw(e);
		}
		
		return input;
	}

}
