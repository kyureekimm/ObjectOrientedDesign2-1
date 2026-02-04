import java.util.Scanner;

public class Practice_69 {
    public static void main(String[] args) {
		// 여기에 필요한 코드를 작성하세요.
        Scanner sc = new Scanner(System.in);
        
        //리스트 크기
        RandomList<Integer> iList = new RandomList<>();
        int size = sc.nextInt();
        
        for (int i = 0; i < size; i++) {
            //추가하고 싶은 정수 입력
            iList.add(sc.nextInt());
        }
        System.out.println("리스트의 내용을 출력합니다.");
        iList.print();
        
        System.out.println("\n마지막 원소 출력: " + iList.selectLast());
        
        //문자열 RandomList 생성
        RandomList<String> sList = new RandomList<String>();
        size = sc.nextInt();
        for (int i = 0; i < size; i++) {
            sList.add(sc.next());
        }
        System.out.println("\n리스트의 내용을 출력합니다.");
        sList.print();
        
        System.out.println("\n마지막 원소 출력: " + sList.selectLast());
        
        
        sc.close();
    }
}