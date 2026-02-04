import java.util.Scanner;
public class Practice_66 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        String[] sArray = {"하나", "두울", "세엣"};
        Integer[] iArray = {10, 20, 30, 40};
        
        System.out.println("문자열 배열의 내용입니다.");
        MyArray.displayArray(sArray);
        
        System.out.println();
        System.out.println();
        
        int index;
        for (int i = 0; i < 2; i++) {
            index = sc.nextInt();
            System.out.print(index+"번 인덱스 저장 내용: ");
            try {
                    System.out.println(MyArray.pickNew(sArray, index));
            }
            catch (NoSuchIndexException e) {
                System.out.println(e.getMessage() + "null");
            }
        } 
        
        //0번 인덱스와 교환하고 싶은 인덱스 입력
        int ex = sc.nextInt();
        MyArray.swap(sArray, 0, ex);
        
        System.out.println();
        System.out.println("변경 후 문자열 배열");
        MyArray.displayArray(sArray);
        
        
        System.out.println();
        System.out.println();
        System.out.println("정수형 배열의 내용입니다.");
        MyArray.displayArray(iArray);
        
        System.out.println();
         //찾고싶은 배열입력
        
        for (int i = 0; i < 2; i++) {
            index = sc.nextInt();
            System.out.print(index+"번 인덱스 저장 내용: ");
            try {
                    System.out.println(MyArray.pickNew(iArray, index));
            }
            catch (NoSuchIndexException e) {
                System.out.println(e.getMessage() + "null");
            }
        } 
        //0번 인덱스와 교환하고 싶은 인덱스 입력
        ex = sc.nextInt();
        MyArray.swap(iArray, 0, ex);
        
        System.out.println();
        System.out.println("변경 후 문자열 배열");
        MyArray.displayArray(iArray);
        
        
        
        sc.close();
	}
}


/*  예외처리 안하는 pick메소드 버전
import java.util.Scanner;

public class Practice66 {
    public static void main(String[] args) {
		// 여기에 필요한 코드를 작성하세요.
        Scanner sc = new Scanner(System.in);
		
		String[] sArray = {"하나", "두울", "세엣"};
		Integer[] iArray = {10, 20, 30, 40};
		
		System.out.println("문자열 배열의 내용입니다.");
		MyArray.displayArray(sArray);
		
		System.out.println();
		for(int i = 0; i < 2; i++) {
			//System.out.print("문자열 배열에서 찾고 싶은 인덱스를 입력하세요: ");
            System.out.println();
			int index = sc.nextInt();
			System.out.print(index + "번 인덱스 저장 내용: ");
			System.out.println(MyArray.pick(sArray, index));
		}

		
		//System.out.print("0번 인덱스에 저장된 값과 교환하고 싶은 인덱스를 선택하세요: ");
		int swapIndex = sc.nextInt();
		MyArray.swap(sArray, 0, swapIndex);
		System.out.println("변경 후 문자열 배열");
		MyArray.displayArray(sArray);
		
		
		
		System.out.println();
		System.out.println("\n정수형 배열의 내용입니다.");
		MyArray.displayArray(iArray);
		
		System.out.println();
		for(int i = 0; i < 2; i++) {
			//System.out.print("정수 배열에서 찾고 싶은 인덱스를 입력하세요: ");
            System.out.println();
			int index = sc.nextInt();
			System.out.print(index + "번 인덱스 저장 내용: ");
			System.out.println(MyArray.pick(iArray, index));
		}
		
		System.out.println();
		//System.out.print("0번 인덱스에 저장된 값과 교환하고 싶은 인덱스를 선택하세요: ");
		int swapIndex2 = sc.nextInt();
		MyArray.swap(iArray, 0, swapIndex2);
		System.out.println("변경 후 문자열 배열");
		MyArray.displayArray(iArray);
		
		
		sc.close();
    }
}

// 필요한 클래스 코드를 완성하세요.

class MyArray {
	static <T> T pick(T a[], int index) {
		if (index > 2 || index < 0) {
			System.out.print("인덱스가 범위를 벗어났습니다 >> ");
			return null;
		}
		return a[index];
	}
	
	static <T> void displayArray(T a[]) {
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + "     ");
		}
	}
	
	static <T> void swap(T a[], int i, int j) {
		T temp;
		temp = a[i];
		a[i] = a[j];
		a[j] = temp;
	}
}
 */
