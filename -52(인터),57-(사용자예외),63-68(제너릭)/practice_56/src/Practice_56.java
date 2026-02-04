import java.util.Scanner;
public class Practice_56 {

	public static void main(String[] args) {
		
		
		int[] iArray = getInput();
		
		for (int i = 0; i < iArray.length; i++) {
			iArray[i] = i * 20;
		}
		
		for (int x : iArray) {
			System.out.print(x + "     ");
		}
		
		
	}
	
	public static int[] getInput() {
		Scanner sc = new Scanner(System.in);
		
		//System.out.print("배열의 크기를 입력하세요: ");
		String str = sc.next();
		
		try { //예외가 생길 가능성이 있는 코드
	         int num = Integer.parseInt(str);
	         int[] rslt = makeArray(num);
	         
	         return rslt;
	      } catch (NumberFormatException e) {//예외발생 클래스명 e
	         System.out.println("잘못된 형식의 숫자입니다."); //예외처리코드
	         
	         return new int[0];
	      } finally {
	         sc.close();
	      }
		
	}
	
	public static int[] makeArray(int size) {
		
		try {
			int[] rslt = new int[size];
			return rslt;
		}catch (NegativeArraySizeException e) {
			System.out.println("배열의 크기가 음수입니다.");
			return new int[0];
		}
		
	}

}
