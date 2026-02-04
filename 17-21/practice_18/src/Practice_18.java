import java.util.Scanner;
public class Practice_18 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("배열의 길이: ");
		int len = sc.nextInt();
		
		System.out.println("숫자를 입력하세요: ");
		int[] a = new int[len];
		for (int i = 0; i < len; i++) {
			a[i] = sc.nextInt();
		}
		
		System.out.println("배열에 저장된 숫자: ");
		printArray(a);
		
		System.out.print("\n찿고 싶은 숫자를 입력하세요: ");
		int search = sc.nextInt();
		
		
		
		if (searchArray(a, search) == -1) {
			System.out.println("\n입력한 숫자 " + search + "는 배열에 없습니다.");
		}
		else {
			System.out.println("\n입력한 숫자 " + search + "는 배열의 " + searchArray(a, search) +  "번 자리에 있습니다.");
		}
		
		sc.close();
	}
	
	public static void printArray(int[] array) {
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + "     ");
		}
	}
	public static int searchArray(int[] array, int key) {
		int cnt = 0;
		int found = -1;
		for (int i = 0; i < array.length; i++) {
			if (array[i] != key) {
				cnt++;
				continue;
			} else {
				return cnt;
			}
		}
		return found;
	}

	

}
