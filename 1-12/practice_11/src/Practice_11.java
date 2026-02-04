//컴퓨터학과 20220746 김규리
import java.util.Scanner;
public class Practice_11 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        while (true) {
         int num = sc.nextInt();
         
         	if (num <= 0) {
         		System.out.println("잘못된 입력입니다. 다시 입력하세요.");
         	}
         	else if (num == 1) {
         		System.out.println("입력된 숫자 1은 소수가 아닙니다.\n");
         		break;
         	}
            else {
            boolean isPrime = true;
            
            for (int i = 2; i < num; i++) {
               if(num % i == 0) {
                  isPrime = false;
               }
            }
            
            if (isPrime) {
               System.out.println("입력된 숫자 " + num + "은 소수입니다.");
            }
                else {
               System.out.println("입력된 숫자 " + num + "은 소수가 아닙니다.");
            }
            break;
         }
      }
      sc.close();

	}

}
