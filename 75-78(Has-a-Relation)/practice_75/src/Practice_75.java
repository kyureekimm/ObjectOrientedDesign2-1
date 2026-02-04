import java.util.Scanner;
public class Practice_75 {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
        
       
        Circle c1 = new Circle();
        System.out.println("첫번째 원 c1의 정보입니다.");
        System.out.println(c1.toString());
        
        //두번째 원 정보 입력
        Circle c2 = new Circle(sc.nextInt(), sc.nextInt(), sc.nextInt());
        System.out.println("\n두번째 원 c2의 정보입니다.");
        System.out.println(c2.toString());
        
        //세번째 원 
        Point p3 = new Point();
        p3.setX(60);
        p3.setY(70);
        Circle c3 = new Circle(p3, 80);
        System.out.println("\n세번째 원 c3의 정보입니다.");
        System.out.println(c3.toString());
        
        //4번째 원 입력
        Point p4 = new Point();
        p3.setX(sc.nextInt());
        p3.setY(sc.nextInt());
        Circle c4 = new Circle(p4, sc.nextInt());
        System.out.println("\n네번째 원 c4의 정보입니다.");
        System.out.println(c4.toString());
        
        //다시 출력
        System.out.println("\n첫 번째 원 c1의 정보입니다.");
	      System.out.println(c1.toString());
	      
	      System.out.println("\n두 번째 원 c2의 정보입니다.");
	      System.out.println(c2.toString());
	      
	      System.out.println("\n세 번째 원 c3의 정보입니다.");
	      System.out.println(c3.toString());
	      
	      System.out.println("\n네 번째 원 c4의 정보입니다.");
	      System.out.println(c4.toString());
        
        sc.close();
	}

}
