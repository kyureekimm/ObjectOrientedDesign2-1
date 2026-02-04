//컴퓨터학과 20220746 김규리
import java.util.Scanner;
public class Practice_10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        
        int num, sum = 0, count = 0;
        float avg = 0;
        do {
            num = sc.nextInt();
            if (num < 0) {
                System.out.println("음수가 입력되었습니다. 다시 입력하세요.");
            }
            else {
                sum += num;
                count++;
            }
        } while (num != 0);
        
        avg = (float)(sum) / (count - 1);
        
        System.out.println("입력된 숫자들의 합은 " + sum + "입니다.");
        System.out.println("입력된 숫자들 중에서 0보다 큰 숫자의 개수는 " + (count-1) + "입니다.");
        String str = String.format("입력된 숫자들의 평균은 %.2f입니다.", avg);
        System.out.println(str);

		
		
		sc.close();

	}

}
