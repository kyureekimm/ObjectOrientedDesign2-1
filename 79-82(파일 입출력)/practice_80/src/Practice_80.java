import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Scanner;
public class Practice_80 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		ArrayList<Integer> list = new ArrayList<>();
		
		System.out.print("난수값이 저장된 파일 이름을 입력하세요: ");
		String fname = sc.next();
		
		try {
			Scanner scan = new Scanner(new FileReader(fname));
			
			System.out.println("파일에서 난수를 읽어 들입니다.");
			while(scan.hasNextInt()) {
				list.add(scan.nextInt());
			}
			
			int[] arr = new int[list.size()];
			int[] newArr = new int[list.size()];
			
			System.out.println("난수의 개수는 모두 " + list.size() + "개입니다.");
			for(int i =0; i < list.size(); i++) {
				arr[i] = list.get(i);
				System.out.print(arr[i] + "     ");
				if(i % 10 == 9) 
					System.out.println();
			}
			System.out.println();
			
			Collections.sort(list);
			
			System.out.println("정렬된 난수는 다음과 같습니다.");
			for (int i = 0; i < list.size(); i++) {
				newArr[i] = list.get(i);
				System.out.print(newArr + "     ");
				if(i % 10 == 9) 
					System.out.println();
			}
			System.out.println();
			
			if (scan != null) {
				scan.close();
			}
		}
		catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
		sc.close();
	}

}
