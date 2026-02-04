import java.util.Scanner;
public class Practice_69 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        
        System.out.println("정수형 RandomList를 생성합니다.");
        System.out.print("리스트의 크기를 입력하세요: ");
        int size = sc.nextInt();
        RandomList<Integer> r = new RandomList<Integer>();
       
        for (int i = 0; i < size; i++) {
        	System.out.print("추가하고 싶은 정수를 입력하세요: ");
            r.add(sc.nextInt());
        }
        System.out.println("리스트의 내용을 출력합니다.");
        r.print();
        
        System.out.println("마지막 원소 출력: " + r.selectLast());
        
        RandomList<String> sList = new RandomList<>();
        size = sc.nextInt();
        
        for (int i = 0; i < size; i++) {
        	System.out.print("추가하고 싶은 문자를 입력하세요: ");
            sList.add(sc.next());
        }
        System.out.println("\n리스트의 내용을 출력합니다.");
        sList.print();
        
        System.out.println("마지막 원소 출력: " + sList.selectLast());
        
        sc.close();
	}

}
