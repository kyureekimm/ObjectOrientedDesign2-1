//컴퓨터학과 20220746 김규리
import java.util.Scanner;
public class Practice_2 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("화씨 온도를 입력하세요: ");
		int fahrenheit = sc.nextInt();
		
		double celcius = (double)5/9 * (fahrenheit - 32);
		String str = String.format("%.2f", celcius);
		System.out.println("해당하는 섭씨 온도는 " + str + "입니다.");
	
		
		
		
		
		
		sc.close();
		
		
	}

}
