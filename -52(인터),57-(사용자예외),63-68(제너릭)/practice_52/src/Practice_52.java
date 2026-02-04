import java.util.Scanner;
public class Practice_52 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		Shape[] s = new Shape[3];
		Rectangle r = new Rectangle();
		Triangle t = new Triangle();
		
		for (int i = 0; i < s.length; i++) {
			s[i] = new Shape();
		}
		
		s[0].setX(sc.nextInt());
		s[0].setY(sc.nextInt());
		
		r.setX(sc.nextInt());
		r.setY(sc.nextInt());
		r.setWidth(sc.nextDouble());
		r.setLength(sc.nextDouble());
		s[1] = (Rectangle)r;
		
		t.setX(sc.nextInt());
		t.setY(sc.nextInt());
		t.setBase(sc.nextDouble());
		t.setHeight(sc.nextDouble());
		s[2] = (Triangle)t;
		
		System.out.println("입력된 정보입니다.\n");
		
		for (int i = 0; i < s.length; i++) {
	         System.out.println((i + 1) + s[i].toString());
	    }
		 
		
		int dx = sc.nextInt();
	    int dy = sc.nextInt(); 
	    for (int i = 0; i < s.length; i++) {
	         s[i].move(dx, dy);
	    }


	    System.out.println("\n이동 후의 정보입니다.\n");
	      
	      for (int i = 0; i < s.length; i++) {
	         System.out.println((i + 1) + s[i].toString());
	      }
	      
	      sc.close();

		
		
	}

}
