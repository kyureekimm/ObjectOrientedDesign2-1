import java.util.Scanner;
import java.util.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Practice_79 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("원하는 난수의 개수를 입력하세요: ");
		int size = sc.nextInt();
		System.out.print("난수 값의 범위를 설정하세요: ");
		int range = sc.nextInt();
		
		int[] array = new int[size];
		
		ArrayList<Integer> list = new ArrayList<>();
		
		for (int i = 0; i <= range; i++) {
			list.add(i);
		}
		Collections.shuffle(list);
		
		for (int i = 0; i < size; i++) {
			array[i] = list.get(i);
			System.out.print(array[i] + "     ");
			if ((i + 1) % 10 == 0)
				System.out.println();
		}

		System.out.print("\n난수 값을 저장할 파일 이름을 입력하세요: ");
		String fname = sc.next();
		
		try {
			PrintWriter pw = new PrintWriter(new FileWriter(fname));
			
			for (int i =0; i < size; i++)
				pw.println(array[i]);
			if (pw != null)
				pw.close();
			System.out.println("파일 " + fname + "에 난수값이 저장되었습니다.");
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		sc.close();
	}

}
