import java.util.Scanner;

public class Practice_54 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.print("정수를입력하세요" );
			String str = sc.next();
			
			int num = Integer.parseInt(str);
			int[] array = new int[num];
			
			for (int i = 0; i < array.length; i++) {
				array[i] = i * 20;
			}
		}catch (NumberFormatException e) {
			System.out.println("숫자 형식 오류");
		}catch (NegativeArraySizeException e) {
			System.out.println("배열 크기 음수 오류");
			return;
		}catch (Exception e) {
			System.out.println("오류");
		}finally {
			System.out.println("반드시 처리할 앨");
			sc.close();
		}
		
		System.out.println("continue running");
	}

}
