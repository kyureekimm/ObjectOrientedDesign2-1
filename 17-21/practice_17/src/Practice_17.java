import java.util.Scanner;
public class Practice_17 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int i;
		int[] a1 = new int[10];
		for (i = 0; i < a1.length; i++) {
			a1[i] = sc.nextInt();
		}
		
		for (i = 0; i < a1.length; i++) {
			System.out.print(a1[i] + "     ");
		}
		System.out.println();
		
		for (i = a1.length - 1; i >= 0; i--) {
			System.out.print(a1[i] + "     ");
		}
		
		int total = 0;
		for(i = 0; i < a1.length; i++) {
			total += a1[i];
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
