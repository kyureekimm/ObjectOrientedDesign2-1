import java.util.Scanner;
public class Practice_36 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		
		Date[] dataList = new Date[5];
		
		for (int i = 0; i < 5; i++) {
			System.out.print(i + 1 + " 번째 날짜를 입력하세요: ");
			dataList[i] = new Date(sc.nextInt(), sc.nextInt(), sc.nextInt());
		}
		
		System.out.println("\n");
		for (int i = 0; i < 5; i++) {
			System.out.println(i + 1 +"번째 날짜는 " + dataList[i].toString() + "입니다.");
		}
		
		sc.close();
	}

}
