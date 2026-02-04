import java.util.Scanner;
public class Practice_20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
		
		int i;
		int[] a1 = new int[10];
		for (i = 0; i < a1.length; i++) {
			a1[i] = sc.nextInt();
		}
		
		for (int value : a1) {
			System.out.print(value + " ");
		}
		System.out.println();
		
		for (i = a1.length - 1; i >= 0; i--) {
			System.out.print(a1[i] + "     ");
		} //for-each 문은 배열의 내용을 0번 인덱스부터 차례차례 처리할때만 가능 
		  // 역순, 일부 불가능
		
		int total = 0;
		for(int value : a1) {
			total += value;
		}
		System.out.println("\n총합: " + total);
		
		int count = 0;
		for (i = 0; i < a1.length; i++) {
			count++;
		}
		double average = (double)total / count;
		String str = String.format("%.2f", average);
		System.out.println("평균: " + str);
		
		sc.close();
		
	}

}
