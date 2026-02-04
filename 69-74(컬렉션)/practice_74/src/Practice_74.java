//컴퓨터학과 20220746 김규리
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Practice_74 {
	
	//사용자에게 입력받은 내용 Config객체에 저장하여 전달
	private static Config getInput() throws ImproperKeyValueException {
		Scanner sc = new Scanner(System.in);
		//원하는 난수 개수 입력
    		int size = sc.nextInt();
		//난수값의 범위 설정
  		int range = sc.nextInt();
		//키값 입력
		int key = sc.nextInt();
		
		Config c = new Config(size, range, key);

		sc.close();
		
		if (key > range) {
			throw (new ImproperKeyValueException());
		}
		return c;
	}
	
	//Config객체에 저장된 값에 해당하는 난수 리스트 생서하여 반환
		private static ArrayList<Integer> getRandomNumbers(Config c) {
			ArrayList<Integer> random = new ArrayList<>();
			for (int i = 0; i < c.range; i++) {
				random.add(i);
			}

			Collections.shuffle(random);
			ArrayList<Integer> randomList = new ArrayList<>();
			for (int i = 0; i < c.size; i++) {
				randomList.add(random.get(i));
			}

			return randomList;
			
		}
		
		//1줄에 10개씩 리스트에 내용 출력
		private static void printArray(ArrayList<Integer> list){
			int i = 0; 
			for (int arr : list) {
				System.out.print(arr + "     ");
				if (i == 9)
					System.out.println();
				i++;
			}
			System.out.println();

		}
		//리스트에 키 값 있으면 true,  없으면 false
		private static boolean searchArray(ArrayList<Integer> list, Integer key) {
			for (int arr : list) {
				if ( arr == key)
					return true;
			}
			return false;
		}
	
	
	public static void main(String[] args) {
		Config c;
		

		try{
			c = getInput();
			int i = 0;
			while(true) {
				ArrayList<Integer> list = getRandomNumbers(c);

				System.out.print("(" + (i+1) + "차) ");
				printArray(list);
				if (searchArray(list, c.key) == true) {
					System.out.println(i+1 + "차 실행에서 난수 "+ c.key +"이 발생했으므로 프로그램을 종료합니다.");
					break;
				}
			
				i++;
			}
		}
		catch (ImproperKeyValueException e) {
			System.out.println("난수값의 범위가 잘못되었습니다.");
		}
	}

}
