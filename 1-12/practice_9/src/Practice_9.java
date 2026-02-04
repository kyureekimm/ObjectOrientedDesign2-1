//컴퓨터학과 20220746 김규리
import java.util.Scanner;
public class Practice_9 {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        
	        int num, total = 0;
	        
	        do {
	            num = sc.nextInt();
	            if (num < 0) {
	                System.out.println("음수가 입력되었습니다. 다시 입력하세요.");
	            }
	            else {
	                total += num;
	            }
	            
	        } while (num != 0);
	        
	        System.out.println("입력된 숫자들의 합은 " + total + "입니다.");

	        sc.close();
	    }

	}
