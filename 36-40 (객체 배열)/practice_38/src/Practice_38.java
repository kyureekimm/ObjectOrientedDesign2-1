import java.util.Scanner;
public class Practice_38 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Date[] dateList = new Date[5];
		
		for (int i = 0; i < dateList.length; i++) {
			System.out.print(i + 1  +"번째 날짜를 입력하세요: ");
			dateList[i] = new Date(sc.nextInt(),sc.nextInt(), sc.nextInt());
		}
		
		int index = 1;
		Date earlist = dateList[0];
		for (int i = 1; i < dateList.length; i++) {
			if (Date.compareDate(earlist, dateList[i]) > 0) {
				earlist = dateList[i];
				index = i + 1;
			}
		}
		
		System.out.println("가장 빠른 날짜는 " + index + "번째 입력된 " + earlist.toString() + "입니다.");
		
		
		
		sc.close();
	}

}
