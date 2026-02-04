//컴퓨터학과 20220746 김규리
import java.util.Scanner;
public class Practice_3 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("인치 값을 입력하세요: ");
		double inch = sc.nextDouble();
		
		double centimeter = 2.54 * inch;
		System.out.println("해당하는 센티미터 값은 " + (int)centimeter + "입니다.");

		sc.close();
	}

}
