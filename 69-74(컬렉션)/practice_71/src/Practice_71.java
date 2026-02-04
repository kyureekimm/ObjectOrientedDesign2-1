import java.util.HashSet;
import java.util.Scanner;
public class Practice_71 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		HashSet<Integer> s = new HashSet<Integer>();
		//LinkedHastSet - 입력된 순서대로 출력
		//TreeSet - 알파벳 순서대로 정렬

		/*
		 int count = 0;
        
        while (count < 5) {
            int num = sc.nextInt();
            
            if (hs.contains(num)) {
                System.out.println(count+"개의 숫자가 입력되었습니다.");
                continue;
            }
            else {
                hs.add(num);
                System.out.println(count+1+"개의 숫자가 입력되었습니다.");
                count++;
            }
        }
		 */
		
		for (int i = 0; i < 5; i++) {
			System.out.print("숫자를 입력하세요: ");
			int num = sc.nextInt();
			
			if(!s.contains(num)) {
				s.add(num);
				System.out.println(i+1 +"개의 숫자가 입력되었습니다.");
				
			}
			else {
				s.remove(i);
				System.out.println(i +"개의 숫자가 입력되었습니다.");
				i--;
			}
		}
		
		System.out.print(s);
		
		sc.close();
		
	}

}
