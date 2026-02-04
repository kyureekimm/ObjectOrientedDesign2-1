//컴퓨터학과 20220746 김규리
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Practice_73 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		
		
		System.out.print("원하는 난수의 개수를 입력하세요: ");
		int size = sc.nextInt();
		
		System.out.print("난수값의 범위를 설정하세요: ");
		int range = sc.nextInt();
		
		ArrayList<Integer> list = getRandomList(size, range);
		
		//생성된 난수 배열 출력
		System.out.println("생성된 난수 배열은 다음과 같습니다");
		printArray10PerLine(list, size);
		
		ArrayList<Integer> Alist = new ArrayList<Integer>();
		System.out.println("\n정렬된 난수 배열은 다음과 같습니다");
		
		for (int i = 0; i < size; i++) {
			Alist.add(list.get(i));
		}
		Collections.sort(Alist);
		printArray10PerLine(Alist, size);
		
		
		
		System.out.println("\n원래의 난수 배열은 다음과 같습니다");
		printArray10PerLine(list, size);
		
		int max = Collections.max(list);
		int min = Collections.min(list);
		System.out.println();
		System.out.println("가장 큰 값: " + max + ", 가장 작은 값: " + min);
		
		sc.close();
	}

	public static void printArray10PerLine(ArrayList<Integer> a, int size) {
		/*
		for (int i = 0; i < size; i++) {
			if (i % 10 == 0) 
				System.out.println();
			System.out.print(a.get(i) + "     ");
		}
		*/
		int count = 0;
		for (int x : a) {
			count++;
			if (count == 10) {
				System.out.println();
			}
			else {
				System.out.print(x + "     ");
			}
		}
	}
	
	public static ArrayList<Integer> getRandomList(int size, int range) {
		ArrayList<Integer> list2 =  new ArrayList<Integer>();
		for (int i = 0; i <= range; i++) {
			list2.add(i);
		}
		Collections.shuffle(list2);
		
		ArrayList<Integer> result = new ArrayList<Integer>();
		for (int i = 0; i < size; i++) {
			result.add(list2.get(i));
		}
		
		return result;
	}
}
