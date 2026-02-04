//ㅅㅂ 도랐다 내가 해냈음.
import java.util.Scanner;

public class Practice_60 {

	  // 메인 메소드를 변경하지 마세요.
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
   
      System.out.print("컴퓨터의 생성: ");
      String com = getValidInput(sc);
      
      System.out.print("당신의 입력: ");
      String you = getValidInput(sc);

      switch (whoswin(com, you))  {
         case 0 : System.out.println("비겼습니다."); break;
         case 1 : System.out.println("당신이 이겼습니다."); break;
         case -1 : System.out.println("컴퓨터가 이겼습니다.");
      }

      sc.close();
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
	
	static String getValidInput(Scanner s)  {
		
		String input;
		
		while(true) {
			try {
				input = getInput(s);
				break;
			}
			catch (InvalidInputException e){
				System.out.print("잘못된 입력입니다. 다시 입력하세요.");
				continue;
			}
		}
		
		return input;
	
	}
}
	
		
	


