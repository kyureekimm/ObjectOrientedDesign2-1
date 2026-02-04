import java.util.Scanner;
public class Practice_64 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		String str1 = sc.next();
		String str2 = sc.next();
		MyPair<String> a1 = new MyPair<String>(str1, str2);
		System.out.println(a1.toString());
		
		//System.out.print("변경할 원소 선택: ");
		int index = sc.nextInt();
		//System.out.print("변경할 원소 입력: ");
		if (index == 1) {
			a1.setFirst(sc.next());
		}
		else {
			a1.setSecond(sc.next());
		}
		System.out.println(a1.toString());
		
		int i1 = sc.nextInt();
		int i2 = sc.nextInt();
		
		MyPair<Integer> a2 = new MyPair<Integer>(i1, i2);
		System.out.println(a2.toString());
		System.out.println(a2.getFirst() +" + " + a2.getSecond() + " = " + (a2.getFirst() + a2.getSecond()));
		sc.close();
	}

}
