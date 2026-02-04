import java.util.Scanner;
public class Practice_58 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//System.out.println("10개의 숫자를 입력하세요: ");
		
		int[] array = new int[10];
		for (int i = 0; i < array.length; i++) {
			array[i] = sc.nextInt();
		}
		
		
		System.out.println("배열에 저장된 숫자입니다.");
		/*
		 for (int x : Array) {
            System.out.print(x + "     ");
        }
		 */
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + "     ");
		}
		
		//System.out.print("\n숫자를 하나 입력하세요: ");
		int key = sc.nextInt();
		
		try {
			System.out.println("\n입력된 숫자 " + key +"는 인덱스 " + searchArray(array, key) + "번에 존재합니다.");
		} catch (NotFoundException e) {
			System.out.println("\n입력된 숫자 " + key +"는 배열에 존재하지 않습니다.");
		}
		
		sc.close();
	}
	
	public static int searchArray(int[] array ,int key) throws NotFoundException{
 	
		for(int i = 0; i < array.length; i++) {
	         if(array[i] == key) {
	            return i;
	         }
	      }
		/*
	    NotFoundException e = new NotFoundException();
        throw(e);
	       */
	    throw (new NotFoundException());

	      
		
	}

}
