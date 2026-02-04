import java.util.Scanner;
public class Practice_76 {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
        
        //첫번째 영화정보
        Movie m1 = new Movie();
        
        //두번째 영화정보 입력
        Movie m2 = new Movie(sc.next(), sc.next());
        Date d2 = new Date(sc.nextInt(), sc.nextInt(), sc.nextInt());
        m2.setViewDay(d2);
        
        //세번째 영화정보 입력
        String title2 = sc.next();
        String direc2 = sc.next();
        Date d3 = new Date(sc.nextInt(), sc.nextInt(), sc.nextInt());
        Movie m3 = new Movie(title2, direc2, d3);
        
        
        //영화정보 출력
        System.out.println("첫 번째 영화의 정보입니다.");
        System.out.println(m1.toString());
        
        System.out.println("\n두 번째 영화의 정보입니다.");
        System.out.println(m2.toString());
        
        System.out.println("\n세 번째 영화의 정보입니다.");
        System.out.println(m3.toString());
                           
        sc.close();
	}

}
