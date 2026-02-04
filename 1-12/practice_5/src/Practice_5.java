//컴퓨터학과 20220746 김규리
import java.util.Scanner;
public class Practice_5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("정수를 입력하세요: ");
		int num = sc.nextInt();
		
		if (num >= 10) {
			System.out.print("입력한 정수 " + num + "의 절대값은 " + num + "입니다.");
		}else {
			System.out.print("입력한 정수 " + num + "의 절대값은 " + (0-num) + "입니다.");
		}

		sc.close();
	}

}
