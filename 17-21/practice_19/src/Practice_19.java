import java.util.Scanner;
public class Practice_19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[] a1 = new int[3];
		System.out.print("첫번째 배열 입력: ");
		int i;
		for (i = 0; i < a1.length; i++) {
			a1[i] = sc.nextInt();
		}
		
		int[] a2 = new int[3];
		System.out.print("두번째 배열 입력: ");
		for (i = 0; i < a2.length; i++) {
			a2[i] = sc.nextInt();
		}
		
		System.out.print("첫번째 배열: ");
		for (i = 0; i < a1.length; i++) {
			System.out.print(a1[i] + "     ");
		}
		
		System.out.print("\n두번째 배열: ");
		for (i = 0; i < a2.length; i++) {
			System.out.print(a2[i] + "     ");
		}
		
		int cnt1 = 0;
		for (i = 0; i < 3; i++) {
			if (a1[i] == a2[i]) {
				cnt1++;
			}
			else {
				continue;
			}
		}
		
		int cnt2 = 0;
		for (i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (i != j &&  a1[i] == a2[j]) {
					cnt2++;
				}
				else {
					continue;
				}
			}
		}
		
		System.out.println("\n자리와 값이 모두 같은 숫자: " + cnt1 + "개");
		System.out.println("자리는 다르고 값만 같은 숫자: " + cnt2 + "개");
		
		
		
		sc.close();

	}

}
